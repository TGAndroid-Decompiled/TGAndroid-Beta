package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vo0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vo0(xo0 xo0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = xo0Var;
        this.d = prepaidGiveaway;
        this.b = j;
        this.e = eVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        String str;
        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway;
        long j;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                xo0 xo0Var = (xo0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = xo0Var.V1;
                ArrayList arrayList2 = xo0Var.T1;
                TLRPC.Chat chat = xo0Var.S1;
                ArrayList arrayList3 = xo0Var.U1;
                ArrayList arrayList4 = xo0Var.W1;
                n8 n8Var = xo0Var.h2;
                if (!n8Var.a.R) {
                    if (xo0Var.Y0()) {
                        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                            tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        } else {
                            tL_prepaidStarsGiveaway = null;
                        }
                        if (tL_prepaidStarsGiveaway != null) {
                            j = tL_prepaidStarsGiveaway.stars;
                        } else {
                            j = 0;
                        }
                        qy4 qy4Var = new qy4(xo0Var, prepaidGiveaway, tL_prepaidStarsGiveaway, this.b, j, (byte) 2);
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = pf6.M0(2131753176, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            pdVar.U = ol.T2(pf6.M0(2131753177, null));
                            alertDialog$Builder.j(pf6.M0(2131744558, null), new ah0(qy4Var, (byte) 6));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), new on0((byte) 1));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i5 = xo0Var.Y1;
                    int i6 = mo0.w;
                    if (i5 == 3) {
                        Activity X = ol.X(xo0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.H1;
                        }
                        if (X != null && !X.isFinishing()) {
                            TL_stars.TL_starsGiveawayOption W0 = xo0Var.W0(xo0Var.g2);
                            int U0 = xo0Var.U0();
                            if (W0 != null) {
                                n8Var.a.setLoading(true);
                                int i7 = xo0Var.a2;
                                int i8 = j38.w;
                                if (i7 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                c3b v = c3b.v(xo0Var.a, false);
                                int n = lo0.n(xo0Var.d2);
                                boolean z3 = xo0Var.o2;
                                boolean z4 = xo0Var.n2;
                                String str2 = xo0Var.m2;
                                gg2 gg2Var = new gg2(xo0Var, W0, (byte) 2);
                                int i9 = v.a;
                                if (!zg7.s1(i9).h5()) {
                                    e Q2 = LaunchActivity.Q();
                                    if (Q2 != null && Q2.getContext() != null) {
                                        c3b.d0(Q2.getContext(), Q2.getResourceProvider());
                                        return;
                                    } else {
                                        c3b.d0(X, null);
                                        return;
                                    }
                                }
                                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z2;
                                tL_inputStorePaymentStarsGiveaway.winners_are_visible = z3;
                                tL_inputStorePaymentStarsGiveaway.stars = W0.stars;
                                zg7.s1(i9);
                                tL_inputStorePaymentStarsGiveaway.boost_peer = zg7.l1(chat);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                    int size = arrayList2.size();
                                    int i10 = 0;
                                    while (i10 < size) {
                                        Object obj4 = arrayList2.get(i10);
                                        i10++;
                                        ArrayList<TLRPC.InputPeer> arrayList5 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                        zg7.s1(i9);
                                        arrayList5.add(zg7.k1((TLObject) obj4));
                                    }
                                }
                                int size2 = arrayList.size();
                                int i11 = 0;
                                while (i11 < size2) {
                                    Object obj5 = arrayList.get(i11);
                                    i11++;
                                    tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj5)).iso2);
                                }
                                if (!tL_inputStorePaymentStarsGiveaway.countries_iso2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 4;
                                }
                                if (z4) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                    tL_inputStorePaymentStarsGiveaway.prize_description = str2;
                                }
                                dda.B(i9);
                                tL_inputStorePaymentStarsGiveaway.random_id = dda.D();
                                tL_inputStorePaymentStarsGiveaway.until_date = n;
                                tL_inputStorePaymentStarsGiveaway.currency = W0.currency;
                                tL_inputStorePaymentStarsGiveaway.amount = W0.amount;
                                tL_inputStorePaymentStarsGiveaway.users = U0;
                                if (!d21.b() && aj0.h().j() && (str = W0.store_product) != null) {
                                    ?? obj6 = new Object();
                                    obj6.b = "inapp";
                                    obj6.a = str;
                                    aj0.h().o(Arrays.asList(obj6.a()), new au(v, gg2Var, tL_inputStorePaymentStarsGiveaway, X, (byte) 24));
                                    return;
                                }
                                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                JSONObject u = ux0.u(c3b.F(), false);
                                if (u != null) {
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                    tL_dataJSON.data = u.toString();
                                    tL_payments_getPaymentForm.flags |= 1;
                                }
                                tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                ConnectionsManager.getInstance(i9).sendRequest(tL_payments_getPaymentForm, new ts8(v, gg2Var, tL_inputInvoiceStars, (byte) 20));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (xo0Var.Z1 == 1) {
                        ArrayList c = lo0.c(arrayList3.size(), arrayList4);
                        for (int i12 = 0; i12 < c.size(); i12++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i12);
                            if (tL_premiumGiftCodeOption.months == xo0Var.c2 && arrayList3.size() > 0) {
                                if (lo0.j()) {
                                    Context context = xo0Var.getContext();
                                    stb stbVar = xo0Var.H0;
                                    if (tL_premiumGiftCodeOption.store_product == null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int size3 = arrayList4.size();
                                        int i13 = 0;
                                        while (i13 < size3) {
                                            Object obj7 = arrayList4.get(i13);
                                            i13++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) obj7;
                                            if (tL_premiumGiftCodeOption2.months == tL_premiumGiftCodeOption.months && tL_premiumGiftCodeOption2.store_product != null) {
                                                arrayList6.add(Integer.valueOf(tL_premiumGiftCodeOption2.users));
                                            }
                                        }
                                        String join = TextUtils.join(", ", arrayList6);
                                        int i14 = tL_premiumGiftCodeOption.users;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, stbVar, context);
                                        String M02 = pf6.M0(2131753287, "BoostingReduceQuantity");
                                        pd pdVar2 = alertDialog$Builder2.a;
                                        pdVar2.S = M02;
                                        pdVar2.U = ol.T2(pf6.G(i14, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(pf6.M0(2131747545, "OK"), new dx9((byte) 26));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                n8Var.b(true);
                                lo0.m(arrayList3, tL_premiumGiftCodeOption, xo0Var.S1, null, eVar, new qo0(xo0Var, (byte) 0), new qo0(xo0Var, (byte) 1));
                                return;
                            }
                        }
                        return;
                    } else {
                        ArrayList c2 = lo0.c(xo0Var.U0(), arrayList4);
                        for (int i15 = 0; i15 < c2.size(); i15++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i15);
                            if (tL_premiumGiftCodeOption3.months == xo0Var.c2) {
                                if (lo0.j()) {
                                    List list = xo0Var.P1;
                                    Context context2 = xo0Var.getContext();
                                    stb stbVar2 = xo0Var.H0;
                                    qo0 qo0Var = new qo0(xo0Var, (byte) 2);
                                    if (tL_premiumGiftCodeOption3.store_product == null) {
                                        ArrayList arrayList7 = new ArrayList();
                                        int size4 = arrayList4.size();
                                        int i16 = 0;
                                        while (i16 < size4) {
                                            Object obj8 = arrayList4.get(i16);
                                            i16++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption4 = (TLRPC.TL_premiumGiftCodeOption) obj8;
                                            if (tL_premiumGiftCodeOption4.months == tL_premiumGiftCodeOption3.months && tL_premiumGiftCodeOption4.store_product != null && list.contains(Integer.valueOf(tL_premiumGiftCodeOption4.users))) {
                                                arrayList7.add(tL_premiumGiftCodeOption4);
                                            }
                                        }
                                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption5 = (TLRPC.TL_premiumGiftCodeOption) arrayList7.get(0);
                                        int size5 = arrayList7.size();
                                        int i17 = 0;
                                        while (i17 < size5) {
                                            Object obj9 = arrayList7.get(i17);
                                            i17++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption6 = (TLRPC.TL_premiumGiftCodeOption) obj9;
                                            int i18 = tL_premiumGiftCodeOption3.users;
                                            int i19 = tL_premiumGiftCodeOption6.users;
                                            if (i18 > i19 && i19 > tL_premiumGiftCodeOption5.users) {
                                                tL_premiumGiftCodeOption5 = tL_premiumGiftCodeOption6;
                                            }
                                        }
                                        String G = pf6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                        int i20 = tL_premiumGiftCodeOption3.users;
                                        int i21 = tL_premiumGiftCodeOption5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, stbVar2, context2);
                                        String M03 = pf6.M0(2131753287, "BoostingReduceQuantity");
                                        pd pdVar3 = alertDialog$Builder3.a;
                                        pdVar3.S = M03;
                                        pdVar3.U = ol.T2(pf6.G(i20, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i21)));
                                        alertDialog$Builder3.j(pf6.M0(2131746055, "Reduce"), new o(qo0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                        alertDialog$Builder3.g(pf6.M0(2131752562, "Cancel"), new dx9((byte) 26));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i22 = xo0Var.a2;
                                int i23 = j38.w;
                                if (i22 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = lo0.n(xo0Var.d2);
                                n8Var.b(true);
                                boolean z5 = xo0Var.o2;
                                boolean z6 = xo0Var.n2;
                                String str3 = xo0Var.m2;
                                qo0 qo0Var2 = new qo0(xo0Var, (byte) 3);
                                qo0 qo0Var3 = new qo0(xo0Var, (byte) 4);
                                boolean j2 = lo0.j();
                                int i24 = ygc.t0;
                                if (!j2) {
                                    zg7 s1 = zg7.s1(i24);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                                    TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                    TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                    tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                    tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z5;
                                    tL_inputStorePaymentPremiumGiveaway.prize_description = str3;
                                    tL_inputStorePaymentPremiumGiveaway.until_date = n2;
                                    int i25 = tL_inputStorePaymentPremiumGiveaway.flags;
                                    tL_inputStorePaymentPremiumGiveaway.flags = i25 | 6;
                                    if (z6) {
                                        tL_inputStorePaymentPremiumGiveaway.flags = i25 | 22;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.random_id = System.currentTimeMillis();
                                    tL_inputStorePaymentPremiumGiveaway.additional_peers = new ArrayList<>();
                                    int size6 = arrayList2.size();
                                    int i26 = 0;
                                    while (i26 < size6) {
                                        Object obj10 = arrayList2.get(i26);
                                        int i27 = i26 + 1;
                                        TLObject tLObject = (TLObject) obj10;
                                        if (tLObject instanceof TLRPC.Chat) {
                                            i3 = size6;
                                            i4 = i27;
                                            tL_inputStorePaymentPremiumGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject).id));
                                        } else {
                                            i3 = size6;
                                            i4 = i27;
                                        }
                                        size6 = i3;
                                        i26 = i4;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.currency = tL_premiumGiftCodeOption3.currency;
                                    tL_inputStorePaymentPremiumGiveaway.amount = tL_premiumGiftCodeOption3.amount;
                                    int size7 = arrayList.size();
                                    int i28 = 0;
                                    while (i28 < size7) {
                                        Object obj11 = arrayList.get(i28);
                                        i28++;
                                        tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj11)).iso2);
                                    }
                                    tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiveaway;
                                    tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption3;
                                    JSONObject u2 = ux0.u(eVar.getResourceProvider(), false);
                                    if (u2 != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                        tL_dataJSON2.data = u2.toString();
                                        tL_payments_getPaymentForm2.flags |= 1;
                                    }
                                    tL_payments_getPaymentForm2.invoice = tL_inputInvoicePremiumGiftCode;
                                    connectionsManager.sendRequest(tL_payments_getPaymentForm2, new fo0(qo0Var3, s1, tL_inputInvoicePremiumGiftCode, eVar, qo0Var2, (byte) 0));
                                    return;
                                }
                                zg7 s12 = zg7.s1(i24);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(ygc.t0);
                                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z5;
                                tL_inputStorePaymentPremiumGiveaway2.prize_description = str3;
                                tL_inputStorePaymentPremiumGiveaway2.until_date = n2;
                                int i29 = tL_inputStorePaymentPremiumGiveaway2.flags;
                                tL_inputStorePaymentPremiumGiveaway2.flags = i29 | 6;
                                if (z6) {
                                    tL_inputStorePaymentPremiumGiveaway2.flags = i29 | 22;
                                }
                                tL_inputStorePaymentPremiumGiveaway2.random_id = System.currentTimeMillis();
                                tL_inputStorePaymentPremiumGiveaway2.additional_peers = new ArrayList<>();
                                int size8 = arrayList2.size();
                                int i30 = 0;
                                while (i30 < size8) {
                                    Object obj12 = arrayList2.get(i30);
                                    int i31 = i30 + 1;
                                    TLObject tLObject2 = (TLObject) obj12;
                                    if (tLObject2 instanceof TLRPC.Chat) {
                                        i = size8;
                                        i2 = i31;
                                        tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(s12.j1(-((TLRPC.Chat) tLObject2).id));
                                    } else {
                                        i = size8;
                                        i2 = i31;
                                    }
                                    size8 = i;
                                    i30 = i2;
                                }
                                tL_inputStorePaymentPremiumGiveaway2.boost_peer = s12.j1(-chat.id);
                                int size9 = arrayList.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj13 = arrayList.get(i32);
                                    i32++;
                                    tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj13)).iso2);
                                }
                                ?? obj14 = new Object();
                                obj14.b = "inapp";
                                obj14.a = tL_premiumGiftCodeOption3.store_product;
                                aj0.h().o(Arrays.asList(obj14.a()), new rh(tL_inputStorePaymentPremiumGiveaway2, tL_premiumGiftCodeOption3, connectionsManager2, qo0Var3, qo0Var2, eVar, (byte) 3));
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 1:
                v33 v33Var = (v33) obj3;
                a61 a61Var = (a61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, v33Var.H0, (Context) obj2);
                String M04 = pf6.M0(2131748541, null);
                pd pdVar4 = alertDialog$Builder4.a;
                pdVar4.S = M04;
                pdVar4.U = pf6.M0(2131748542, null);
                alertDialog$Builder4.j(pf6.M0(2131745738, null), new nt0(v33Var, a61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                rl3 rl3Var = (rl3) obj3;
                rl3Var.finishPreviewFragment();
                ol.e3(new fe7(rl3Var, (fg7) obj2, (TLRPC.Dialog) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public vo0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
