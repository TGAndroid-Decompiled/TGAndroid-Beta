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
public final class hp0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hp0(jp0 jp0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = jp0Var;
        this.d = prepaidGiveaway;
        this.b = j;
        this.e = eVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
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
                jp0 jp0Var = (jp0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = jp0Var.V1;
                ArrayList arrayList2 = jp0Var.T1;
                TLRPC.Chat chat = jp0Var.S1;
                ArrayList arrayList3 = jp0Var.U1;
                ArrayList arrayList4 = jp0Var.W1;
                p8 p8Var = jp0Var.h2;
                if (!p8Var.a.R) {
                    if (jp0Var.Y0()) {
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
                        hz4 hz4Var = new hz4(jp0Var, prepaidGiveaway, tL_prepaidStarsGiveaway, this.b, j, (byte) 2);
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = jh6.M0(2131753178, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            ceVar.U = am.V2(jh6.M0(2131753179, null));
                            alertDialog$Builder.j(jh6.M0(2131744491, null), new mh0(hz4Var, (byte) 6));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), new ao0((byte) 1));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i3 = jp0Var.Y1;
                    int i4 = yo0.w;
                    if (i3 == 3) {
                        Activity X = am.X(jp0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.I1;
                        }
                        if (X != null && !X.isFinishing()) {
                            TL_stars.TL_starsGiveawayOption W0 = jp0Var.W0(jp0Var.g2);
                            int U0 = jp0Var.U0();
                            if (W0 != null) {
                                p8Var.a.setLoading(true);
                                int i5 = jp0Var.a2;
                                int i6 = u58.w;
                                if (i5 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                o5b v = o5b.v(jp0Var.a, false);
                                int n = xo0.n(jp0Var.d2);
                                boolean z3 = jp0Var.o2;
                                boolean z4 = jp0Var.n2;
                                String str2 = jp0Var.m2;
                                og2 og2Var = new og2(jp0Var, W0, (byte) 2);
                                int i7 = v.a;
                                if (!li7.s1(i7).j5()) {
                                    e Q2 = LaunchActivity.Q();
                                    if (Q2 != null && Q2.getContext() != null) {
                                        o5b.d0(Q2.getContext(), Q2.getResourceProvider());
                                        return;
                                    } else {
                                        o5b.d0(X, null);
                                        return;
                                    }
                                }
                                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z2;
                                tL_inputStorePaymentStarsGiveaway.winners_are_visible = z3;
                                tL_inputStorePaymentStarsGiveaway.stars = W0.stars;
                                li7.s1(i7);
                                tL_inputStorePaymentStarsGiveaway.boost_peer = li7.l1(chat);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (i8 < size) {
                                        Object obj4 = arrayList2.get(i8);
                                        i8++;
                                        ArrayList<TLRPC.InputPeer> arrayList5 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                        li7.s1(i7);
                                        arrayList5.add(li7.k1((TLObject) obj4));
                                    }
                                }
                                int size2 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size2) {
                                    Object obj5 = arrayList.get(i9);
                                    i9++;
                                    tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj5)).iso2);
                                }
                                if (!tL_inputStorePaymentStarsGiveaway.countries_iso2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 4;
                                }
                                if (z4) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                    tL_inputStorePaymentStarsGiveaway.prize_description = str2;
                                }
                                ifa.B(i7);
                                tL_inputStorePaymentStarsGiveaway.random_id = ifa.D();
                                tL_inputStorePaymentStarsGiveaway.until_date = n;
                                tL_inputStorePaymentStarsGiveaway.currency = W0.currency;
                                tL_inputStorePaymentStarsGiveaway.amount = W0.amount;
                                tL_inputStorePaymentStarsGiveaway.users = U0;
                                if (!o21.b() && mj0.h().j() && (str = W0.store_product) != null) {
                                    ?? obj6 = new Object();
                                    obj6.b = "inapp";
                                    obj6.a = str;
                                    mj0.h().o(Arrays.asList(obj6.a()), new lu(v, og2Var, tL_inputStorePaymentStarsGiveaway, X, (byte) 24));
                                    return;
                                }
                                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                JSONObject u = fy0.u(o5b.F(), false);
                                if (u != null) {
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                    tL_dataJSON.data = u.toString();
                                    tL_payments_getPaymentForm.flags |= 1;
                                }
                                tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                ConnectionsManager.getInstance(i7).sendRequest(tL_payments_getPaymentForm, new fv8(v, og2Var, tL_inputInvoiceStars, (byte) 22));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (jp0Var.Z1 == 1) {
                        ArrayList c = xo0.c(arrayList3.size(), arrayList4);
                        for (int i10 = 0; i10 < c.size(); i10++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i10);
                            if (tL_premiumGiftCodeOption.months == jp0Var.c2 && arrayList3.size() > 0) {
                                if (xo0.j()) {
                                    Context context = jp0Var.getContext();
                                    ewb ewbVar = jp0Var.H0;
                                    if (tL_premiumGiftCodeOption.store_product == null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int size3 = arrayList4.size();
                                        int i11 = 0;
                                        while (i11 < size3) {
                                            Object obj7 = arrayList4.get(i11);
                                            i11++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) obj7;
                                            if (tL_premiumGiftCodeOption2.months == tL_premiumGiftCodeOption.months && tL_premiumGiftCodeOption2.store_product != null) {
                                                arrayList6.add(Integer.valueOf(tL_premiumGiftCodeOption2.users));
                                            }
                                        }
                                        String join = TextUtils.join(", ", arrayList6);
                                        int i12 = tL_premiumGiftCodeOption.users;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ewbVar, context);
                                        String M02 = jh6.M0(2131753289, "BoostingReduceQuantity");
                                        ce ceVar2 = alertDialog$Builder2.a;
                                        ceVar2.S = M02;
                                        ceVar2.U = am.V2(jh6.G(i12, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(jh6.M0(2131747489, "OK"), new sma((byte) 1));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                p8Var.b(true);
                                xo0.m(arrayList3, tL_premiumGiftCodeOption, jp0Var.S1, null, eVar, new cp0(jp0Var, (byte) 0), new cp0(jp0Var, (byte) 1));
                                return;
                            }
                        }
                        return;
                    } else {
                        ArrayList c2 = xo0.c(jp0Var.U0(), arrayList4);
                        for (int i13 = 0; i13 < c2.size(); i13++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i13);
                            if (tL_premiumGiftCodeOption3.months == jp0Var.c2) {
                                if (xo0.j()) {
                                    List list = jp0Var.P1;
                                    Context context2 = jp0Var.getContext();
                                    ewb ewbVar2 = jp0Var.H0;
                                    cp0 cp0Var = new cp0(jp0Var, (byte) 2);
                                    if (tL_premiumGiftCodeOption3.store_product == null) {
                                        ArrayList arrayList7 = new ArrayList();
                                        int size4 = arrayList4.size();
                                        int i14 = 0;
                                        while (i14 < size4) {
                                            Object obj8 = arrayList4.get(i14);
                                            i14++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption4 = (TLRPC.TL_premiumGiftCodeOption) obj8;
                                            if (tL_premiumGiftCodeOption4.months == tL_premiumGiftCodeOption3.months && tL_premiumGiftCodeOption4.store_product != null && list.contains(Integer.valueOf(tL_premiumGiftCodeOption4.users))) {
                                                arrayList7.add(tL_premiumGiftCodeOption4);
                                            }
                                        }
                                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption5 = (TLRPC.TL_premiumGiftCodeOption) arrayList7.get(0);
                                        int size5 = arrayList7.size();
                                        int i15 = 0;
                                        while (i15 < size5) {
                                            Object obj9 = arrayList7.get(i15);
                                            i15++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption6 = (TLRPC.TL_premiumGiftCodeOption) obj9;
                                            int i16 = tL_premiumGiftCodeOption3.users;
                                            int i17 = tL_premiumGiftCodeOption6.users;
                                            if (i16 > i17 && i17 > tL_premiumGiftCodeOption5.users) {
                                                tL_premiumGiftCodeOption5 = tL_premiumGiftCodeOption6;
                                            }
                                        }
                                        String G = jh6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                        int i18 = tL_premiumGiftCodeOption3.users;
                                        int i19 = tL_premiumGiftCodeOption5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ewbVar2, context2);
                                        String M03 = jh6.M0(2131753289, "BoostingReduceQuantity");
                                        ce ceVar3 = alertDialog$Builder3.a;
                                        ceVar3.S = M03;
                                        ceVar3.U = am.V2(jh6.G(i18, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i19)));
                                        alertDialog$Builder3.j(jh6.M0(2131745999, "Reduce"), new o(cp0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                        alertDialog$Builder3.g(jh6.M0(2131752564, "Cancel"), new sma((byte) 1));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i20 = jp0Var.a2;
                                int i21 = u58.w;
                                if (i20 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = xo0.n(jp0Var.d2);
                                p8Var.b(true);
                                boolean z5 = jp0Var.o2;
                                boolean z6 = jp0Var.n2;
                                String str3 = jp0Var.m2;
                                cp0 cp0Var2 = new cp0(jp0Var, (byte) 3);
                                cp0 cp0Var3 = new cp0(jp0Var, (byte) 4);
                                boolean j2 = xo0.j();
                                int i22 = djc.t0;
                                if (!j2) {
                                    li7 s1 = li7.s1(i22);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djc.t0);
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                                    TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                    TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                    tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                    tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z5;
                                    tL_inputStorePaymentPremiumGiveaway.prize_description = str3;
                                    tL_inputStorePaymentPremiumGiveaway.until_date = n2;
                                    int i23 = tL_inputStorePaymentPremiumGiveaway.flags;
                                    tL_inputStorePaymentPremiumGiveaway.flags = i23 | 6;
                                    if (z6) {
                                        tL_inputStorePaymentPremiumGiveaway.flags = i23 | 22;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.random_id = System.currentTimeMillis();
                                    tL_inputStorePaymentPremiumGiveaway.additional_peers = new ArrayList<>();
                                    int size6 = arrayList2.size();
                                    int i24 = 0;
                                    while (i24 < size6) {
                                        Object obj10 = arrayList2.get(i24);
                                        int i25 = i24 + 1;
                                        TLObject tLObject = (TLObject) obj10;
                                        if (tLObject instanceof TLRPC.Chat) {
                                            i = size6;
                                            i2 = i25;
                                            tL_inputStorePaymentPremiumGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject).id));
                                        } else {
                                            i = size6;
                                            i2 = i25;
                                        }
                                        size6 = i;
                                        i24 = i2;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.currency = tL_premiumGiftCodeOption3.currency;
                                    tL_inputStorePaymentPremiumGiveaway.amount = tL_premiumGiftCodeOption3.amount;
                                    int size7 = arrayList.size();
                                    int i26 = 0;
                                    while (i26 < size7) {
                                        Object obj11 = arrayList.get(i26);
                                        i26++;
                                        tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj11)).iso2);
                                    }
                                    tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiveaway;
                                    tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption3;
                                    JSONObject u2 = fy0.u(eVar.getResourceProvider(), false);
                                    if (u2 != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                        tL_dataJSON2.data = u2.toString();
                                        tL_payments_getPaymentForm2.flags |= 1;
                                    }
                                    tL_payments_getPaymentForm2.invoice = tL_inputInvoicePremiumGiftCode;
                                    connectionsManager.sendRequest(tL_payments_getPaymentForm2, new ro0(cp0Var3, s1, tL_inputInvoicePremiumGiftCode, eVar, cp0Var2, (byte) 0));
                                    return;
                                }
                                li7 s12 = li7.s1(i22);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(djc.t0);
                                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z5;
                                tL_inputStorePaymentPremiumGiveaway2.prize_description = str3;
                                tL_inputStorePaymentPremiumGiveaway2.until_date = n2;
                                int i27 = tL_inputStorePaymentPremiumGiveaway2.flags;
                                tL_inputStorePaymentPremiumGiveaway2.flags = i27 | 6;
                                if (z6) {
                                    tL_inputStorePaymentPremiumGiveaway2.flags = i27 | 22;
                                }
                                tL_inputStorePaymentPremiumGiveaway2.random_id = System.currentTimeMillis();
                                tL_inputStorePaymentPremiumGiveaway2.additional_peers = new ArrayList<>();
                                int size8 = arrayList2.size();
                                int i28 = 0;
                                while (i28 < size8) {
                                    Object obj12 = arrayList2.get(i28);
                                    i28++;
                                    TLObject tLObject2 = (TLObject) obj12;
                                    if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(s12.j1(-((TLRPC.Chat) tLObject2).id));
                                    }
                                }
                                tL_inputStorePaymentPremiumGiveaway2.boost_peer = s12.j1(-chat.id);
                                int size9 = arrayList.size();
                                int i29 = 0;
                                while (i29 < size9) {
                                    Object obj13 = arrayList.get(i29);
                                    i29++;
                                    tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj13)).iso2);
                                }
                                ?? obj14 = new Object();
                                obj14.b = "inapp";
                                obj14.a = tL_premiumGiftCodeOption3.store_product;
                                mj0.h().o(Arrays.asList(obj14.a()), new di(tL_inputStorePaymentPremiumGiveaway2, tL_premiumGiftCodeOption3, connectionsManager2, cp0Var3, cp0Var2, eVar, (byte) 3));
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 1:
                e43 e43Var = (e43) obj3;
                l61 l61Var = (l61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, e43Var.H0, (Context) obj2);
                String M04 = jh6.M0(2131748525, null);
                ce ceVar4 = alertDialog$Builder4.a;
                ceVar4.S = M04;
                ceVar4.U = jh6.M0(2131748526, null);
                alertDialog$Builder4.j(jh6.M0(2131745679, null), new yt0(e43Var, l61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                am3 am3Var = (am3) obj3;
                am3Var.finishPreviewFragment();
                am.g3(new rf7(am3Var, (qh7) obj2, (TLRPC.Dialog) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public hp0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
