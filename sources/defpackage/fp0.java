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
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fp0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fp0(hp0 hp0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = hp0Var;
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
                hp0 hp0Var = (hp0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = hp0Var.V1;
                ArrayList arrayList2 = hp0Var.T1;
                TLRPC.Chat chat = hp0Var.S1;
                ArrayList arrayList3 = hp0Var.U1;
                ArrayList arrayList4 = hp0Var.W1;
                p8 p8Var = hp0Var.h2;
                if (!p8Var.a.R) {
                    if (hp0Var.Z0()) {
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
                        e05 e05Var = new e05(hp0Var, prepaidGiveaway, tL_prepaidStarsGiveaway, this.b, j, (byte) 2);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = wi6.M0(2131753178, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = bm.W2(wi6.M0(2131753179, null));
                            alertDialog$Builder.j(wi6.M0(2131744396, null), new mh0(e05Var, (byte) 6));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), new yn0((byte) 1));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i3 = hp0Var.Y1;
                    int i4 = wo0.w;
                    String str2 = "inapp";
                    if (i3 == 3) {
                        Activity X = bm.X(hp0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.L1;
                        }
                        if (X != null && !X.isFinishing()) {
                            TL_stars.TL_starsGiveawayOption X0 = hp0Var.X0(hp0Var.g2);
                            int V0 = hp0Var.V0();
                            if (X0 != null) {
                                p8Var.a.setLoading(true);
                                int i5 = hp0Var.a2;
                                int i6 = s88.w;
                                if (i5 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                a9b v = a9b.v(hp0Var.a, false);
                                int n = vo0.n(hp0Var.d2);
                                boolean z3 = hp0Var.o2;
                                boolean z4 = hp0Var.n2;
                                String str3 = hp0Var.m2;
                                xg2 xg2Var = new xg2(hp0Var, X0, (byte) 2);
                                int i7 = v.a;
                                if (!pk7.u1(i7).l5()) {
                                    e R2 = LaunchActivity.R();
                                    if (R2 != null && R2.getContext() != null) {
                                        a9b.d0(R2.getContext(), R2.getResourceProvider());
                                        return;
                                    } else {
                                        a9b.d0(X, null);
                                        return;
                                    }
                                }
                                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z2;
                                tL_inputStorePaymentStarsGiveaway.winners_are_visible = z3;
                                tL_inputStorePaymentStarsGiveaway.stars = X0.stars;
                                pk7.u1(i7);
                                tL_inputStorePaymentStarsGiveaway.boost_peer = pk7.n1(chat);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (i8 < size) {
                                        Object obj4 = arrayList2.get(i8);
                                        i8++;
                                        ArrayList<TLRPC.InputPeer> arrayList5 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                        pk7.u1(i7);
                                        arrayList5.add(pk7.m1((TLObject) obj4));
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
                                    tL_inputStorePaymentStarsGiveaway.prize_description = str3;
                                }
                                pia.B(i7);
                                tL_inputStorePaymentStarsGiveaway.random_id = pia.D();
                                tL_inputStorePaymentStarsGiveaway.until_date = n;
                                tL_inputStorePaymentStarsGiveaway.currency = X0.currency;
                                tL_inputStorePaymentStarsGiveaway.amount = X0.amount;
                                tL_inputStorePaymentStarsGiveaway.users = V0;
                                if (!l21.b() && mj0.h().j() && (str = X0.store_product) != null) {
                                    ?? obj6 = new Object();
                                    obj6.b = "inapp";
                                    obj6.a = str;
                                    mj0.h().o(Arrays.asList(obj6.a()), new mu(v, xg2Var, tL_inputStorePaymentStarsGiveaway, X, (byte) 24));
                                    return;
                                }
                                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                                JSONObject u = by0.u(a9b.F(), false);
                                if (u != null) {
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                                    tL_dataJSON.data = u.toString();
                                }
                                tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                ConnectionsManager.getInstance(i7).sendRequest(tLMethod_payments_getPaymentForm, new lc8(v, xg2Var, tL_inputInvoiceStars, (byte) 25));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (hp0Var.Z1 == 1) {
                        ArrayList c = vo0.c(arrayList3.size(), arrayList4);
                        for (int i10 = 0; i10 < c.size(); i10++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i10);
                            if (tL_premiumGiftCodeOption.months == hp0Var.c2 && arrayList3.size() > 0) {
                                if (vo0.j()) {
                                    Context context = hp0Var.getContext();
                                    k0c k0cVar = hp0Var.H0;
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
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, k0cVar, context);
                                        String M02 = wi6.M0(2131753289, "BoostingReduceQuantity");
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.S = M02;
                                        deVar2.U = bm.W2(wi6.G(i12, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(wi6.M0(2131747424, "OK"), new ila((byte) 3));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                p8Var.b(true);
                                vo0.m(arrayList3, tL_premiumGiftCodeOption, hp0Var.S1, null, eVar, new ap0(hp0Var, (byte) 0), new ap0(hp0Var, (byte) 1));
                                return;
                            }
                        }
                        return;
                    } else {
                        ArrayList c2 = vo0.c(hp0Var.V0(), arrayList4);
                        int i13 = 0;
                        while (i13 < c2.size()) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i13);
                            if (tL_premiumGiftCodeOption3.months == hp0Var.c2) {
                                if (vo0.j()) {
                                    List list = hp0Var.P1;
                                    Context context2 = hp0Var.getContext();
                                    k0c k0cVar2 = hp0Var.H0;
                                    ap0 ap0Var = new ap0(hp0Var, (byte) 2);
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
                                        int size5 = arrayList7.size();
                                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption5 = (TLRPC.TL_premiumGiftCodeOption) arrayList7.get(0);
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
                                        String G = wi6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                        int i18 = tL_premiumGiftCodeOption3.users;
                                        int i19 = tL_premiumGiftCodeOption5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, k0cVar2, context2);
                                        String M03 = wi6.M0(2131753289, "BoostingReduceQuantity");
                                        de deVar3 = alertDialog$Builder3.a;
                                        deVar3.S = M03;
                                        deVar3.U = bm.W2(wi6.G(i18, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i19)));
                                        alertDialog$Builder3.j(wi6.M0(2131745933, "Reduce"), new o(ap0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                        alertDialog$Builder3.g(wi6.M0(2131752564, "Cancel"), new ila((byte) 3));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i20 = hp0Var.a2;
                                int i21 = s88.w;
                                if (i20 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = vo0.n(hp0Var.d2);
                                p8Var.b(true);
                                boolean z5 = hp0Var.o2;
                                boolean z6 = hp0Var.n2;
                                String str4 = hp0Var.m2;
                                ap0 ap0Var2 = new ap0(hp0Var, (byte) 3);
                                String str5 = str2;
                                ap0 ap0Var3 = new ap0(hp0Var, (byte) 4);
                                boolean j2 = vo0.j();
                                int i22 = znc.t0;
                                if (!j2) {
                                    pk7 u1 = pk7.u1(i22);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
                                    TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm2 = new TLMethod_payments_getPaymentForm();
                                    TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                    TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                    tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                    tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z5;
                                    tL_inputStorePaymentPremiumGiveaway.prize_description = str4;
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
                                            tL_inputStorePaymentPremiumGiveaway.additional_peers.add(u1.l1(-((TLRPC.Chat) tLObject).id));
                                        } else {
                                            i = size6;
                                            i2 = i25;
                                        }
                                        size6 = i;
                                        i24 = i2;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = u1.l1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = u1.l1(-chat.id);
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
                                    JSONObject u2 = by0.u(eVar.getResourceProvider(), false);
                                    if (u2 != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                        tLMethod_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                        tL_dataJSON2.data = u2.toString();
                                    }
                                    tLMethod_payments_getPaymentForm2.invoice = tL_inputInvoicePremiumGiftCode;
                                    connectionsManager.sendRequest(tLMethod_payments_getPaymentForm2, new po0(ap0Var3, u1, tL_inputInvoicePremiumGiftCode, eVar, ap0Var2, (byte) 0));
                                    return;
                                }
                                pk7 u12 = pk7.u1(i22);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(znc.t0);
                                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z5;
                                tL_inputStorePaymentPremiumGiveaway2.prize_description = str4;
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
                                        tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(u12.l1(-((TLRPC.Chat) tLObject2).id));
                                    }
                                }
                                tL_inputStorePaymentPremiumGiveaway2.boost_peer = u12.l1(-chat.id);
                                int size9 = arrayList.size();
                                int i29 = 0;
                                while (i29 < size9) {
                                    Object obj13 = arrayList.get(i29);
                                    i29++;
                                    tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj13)).iso2);
                                }
                                ?? obj14 = new Object();
                                obj14.b = str5;
                                obj14.a = tL_premiumGiftCodeOption3.store_product;
                                mj0.h().o(Arrays.asList(obj14.a()), new ei(tL_inputStorePaymentPremiumGiveaway2, tL_premiumGiftCodeOption3, connectionsManager2, ap0Var3, ap0Var2, eVar, (byte) 3));
                                return;
                            }
                            i13++;
                            str2 = str2;
                        }
                        return;
                    }
                }
                return;
            case 1:
                n43 n43Var = (n43) obj3;
                l61 l61Var = (l61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, n43Var.H0, (Context) obj2);
                String M04 = wi6.M0(2131748467, null);
                de deVar4 = alertDialog$Builder4.a;
                deVar4.S = M04;
                deVar4.U = wi6.M0(2131748468, null);
                alertDialog$Builder4.j(wi6.M0(2131745613, null), new ut0(n43Var, l61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                om3 om3Var = (om3) obj3;
                om3Var.finishPreviewFragment();
                bm.h3(new ph7(om3Var, (vj7) obj2, (TLRPC.Dialog) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public fp0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
