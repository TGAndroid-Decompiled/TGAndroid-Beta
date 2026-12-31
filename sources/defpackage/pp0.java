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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pp0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pp0(rp0 rp0Var, upc upcVar, long j, e eVar) {
        this.a = (byte) 0;
        this.c = rp0Var;
        this.d = upcVar;
        this.b = j;
        this.e = eVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        boolean z2;
        String str;
        wpc wpcVar;
        long j;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                rp0 rp0Var = (rp0) obj3;
                upc upcVar = (upc) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = rp0Var.Y1;
                ArrayList arrayList2 = rp0Var.W1;
                iqb iqbVar = rp0Var.V1;
                ArrayList arrayList3 = rp0Var.X1;
                ArrayList arrayList4 = rp0Var.Z1;
                p8 p8Var = rp0Var.k2;
                if (!p8Var.a.U) {
                    if (rp0Var.Z0()) {
                        if (upcVar instanceof wpc) {
                            wpcVar = (wpc) upcVar;
                        } else {
                            wpcVar = null;
                        }
                        if (wpcVar != null) {
                            j = wpcVar.stars;
                        } else {
                            j = 0;
                        }
                        ky4 ky4Var = new ky4(rp0Var, upcVar, wpcVar, this.b, j, (byte) 2);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = rf6.M0(2131753146, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = pm.X2(rf6.M0(2131753147, null));
                            alertDialog$Builder.j(rf6.M0(2131744333, null), new uf0(ky4Var, (byte) 8));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), new jn0((byte) 3));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i2 = rp0Var.b2;
                    int i3 = gp0.w;
                    byte b2 = 2;
                    if (i2 == 3) {
                        Activity X = pm.X(rp0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.N1;
                        }
                        if (X != null && !X.isFinishing()) {
                            byc X0 = rp0Var.X0(rp0Var.j2);
                            int V0 = rp0Var.V0();
                            if (X0 != null) {
                                p8Var.a.setLoading(true);
                                int i4 = rp0Var.d2;
                                int i5 = n48.w;
                                if (i4 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                l0b v = l0b.v(rp0Var.a, false);
                                int n = fp0.n(rp0Var.g2);
                                boolean z3 = rp0Var.r2;
                                boolean z4 = rp0Var.q2;
                                String str2 = rp0Var.p2;
                                ye2 ye2Var = new ye2(rp0Var, X0, (byte) 4);
                                int i6 = v.a;
                                if (!gg7.w1(i6).n5()) {
                                    e R2 = LaunchActivity.R();
                                    if (R2 != null && R2.getContext() != null) {
                                        l0b.d0(R2.getContext(), R2.getResourceProvider());
                                        return;
                                    } else {
                                        l0b.d0(X, null);
                                        return;
                                    }
                                }
                                o7c o7cVar = new o7c();
                                o7cVar.only_new_subscribers = z2;
                                o7cVar.winners_are_visible = z3;
                                boolean z5 = true;
                                o7cVar.stars = X0.stars;
                                gg7.w1(i6);
                                o7cVar.boost_peer = gg7.o1(iqbVar);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    o7cVar.flags |= 2;
                                    int size = arrayList2.size();
                                    int i7 = 0;
                                    while (i7 < size) {
                                        Object obj4 = arrayList2.get(i7);
                                        i7++;
                                        boolean z6 = z5;
                                        ArrayList<h4c> arrayList5 = o7cVar.additional_peers;
                                        gg7.w1(i6);
                                        arrayList5.add(gg7.r1((TLObject) obj4));
                                        z5 = z6;
                                    }
                                }
                                int size2 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size2) {
                                    Object obj5 = arrayList.get(i8);
                                    i8++;
                                    o7cVar.countries_iso2.add(((qjd) ((TLObject) obj5)).iso2);
                                }
                                if (!o7cVar.countries_iso2.isEmpty()) {
                                    o7cVar.flags |= 4;
                                }
                                if (z4) {
                                    o7cVar.flags |= 16;
                                    o7cVar.prize_description = str2;
                                }
                                hba.B(i6);
                                o7cVar.random_id = hba.D();
                                o7cVar.until_date = n;
                                o7cVar.currency = X0.currency;
                                o7cVar.amount = X0.amount;
                                o7cVar.users = V0;
                                if (!n21.b() && wj0.h().j() && (str = X0.store_product) != null) {
                                    ?? obj6 = new Object();
                                    obj6.b = "inapp";
                                    obj6.a = str;
                                    wj0.h().o(Arrays.asList(obj6.a()), new zu(v, ye2Var, o7cVar, X, (byte) 24));
                                    return;
                                }
                                ?? tLObject = new TLObject();
                                tLObject.purpose = o7cVar;
                                ?? tLMethod = new TLMethod();
                                JSONObject u = cy0.u(l0b.F(), false);
                                if (u != null) {
                                    ?? tLObject2 = new TLObject();
                                    tLMethod.theme_params = tLObject2;
                                    tLObject2.data = u.toString();
                                }
                                tLMethod.invoice = tLObject;
                                ConnectionsManager.getInstance(i6).sendRequest(tLMethod, new z78(v, ye2Var, (Object) tLObject, (byte) 22));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (rp0Var.c2 == 1) {
                        ArrayList c = fp0.c(arrayList3.size(), arrayList4);
                        int i9 = 0;
                        while (i9 < c.size()) {
                            qpc qpcVar = (qpc) c.get(i9);
                            if (qpcVar.months == rp0Var.f2 && arrayList3.size() > 0) {
                                if (fp0.j()) {
                                    Context context = rp0Var.getContext();
                                    wue wueVar = rp0Var.K0;
                                    if (qpcVar.store_product == null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int size3 = arrayList4.size();
                                        int i10 = 0;
                                        while (i10 < size3) {
                                            Object obj7 = arrayList4.get(i10);
                                            i10++;
                                            qpc qpcVar2 = (qpc) obj7;
                                            if (qpcVar2.months == qpcVar.months && qpcVar2.store_product != null) {
                                                arrayList6.add(Integer.valueOf(qpcVar2.users));
                                            }
                                        }
                                        String join = TextUtils.join(", ", arrayList6);
                                        int i11 = qpcVar.users;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wueVar, context);
                                        String M02 = rf6.M0(2131753257, "BoostingReduceQuantity");
                                        bf bfVar2 = alertDialog$Builder2.a;
                                        bfVar2.V = M02;
                                        bfVar2.X = pm.X2(rf6.G(i11, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(rf6.M0(2131747363, "OK"), new qba((byte) 7));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                p8Var.b(true);
                                fp0.m(arrayList3, qpcVar, rp0Var.V1, null, eVar, new kp0(rp0Var, (byte) 1), new kp0(rp0Var, b2));
                                return;
                            }
                            i9++;
                            b2 = 2;
                        }
                        return;
                    } else {
                        ArrayList c2 = fp0.c(rp0Var.V0(), arrayList4);
                        for (int i12 = 0; i12 < c2.size(); i12++) {
                            qpc qpcVar3 = (qpc) c2.get(i12);
                            if (qpcVar3.months == rp0Var.f2) {
                                if (fp0.j()) {
                                    List list = rp0Var.S1;
                                    Context context2 = rp0Var.getContext();
                                    wue wueVar2 = rp0Var.K0;
                                    kp0 kp0Var = new kp0(rp0Var, (byte) 3);
                                    if (qpcVar3.store_product == null) {
                                        ArrayList arrayList7 = new ArrayList();
                                        int size4 = arrayList4.size();
                                        int i13 = 0;
                                        while (i13 < size4) {
                                            Object obj8 = arrayList4.get(i13);
                                            i13++;
                                            qpc qpcVar4 = (qpc) obj8;
                                            if (qpcVar4.months == qpcVar3.months && qpcVar4.store_product != null && list.contains(Integer.valueOf(qpcVar4.users))) {
                                                arrayList7.add(qpcVar4);
                                            }
                                        }
                                        qpc qpcVar5 = (qpc) arrayList7.get(0);
                                        int size5 = arrayList7.size();
                                        int i14 = 0;
                                        while (i14 < size5) {
                                            Object obj9 = arrayList7.get(i14);
                                            i14++;
                                            qpc qpcVar6 = (qpc) obj9;
                                            int i15 = qpcVar3.users;
                                            int i16 = qpcVar6.users;
                                            if (i15 > i16 && i16 > qpcVar5.users) {
                                                qpcVar5 = qpcVar6;
                                            }
                                        }
                                        String G = rf6.G(qpcVar5.months, "GiftMonths", new Object[0]);
                                        int i17 = qpcVar3.users;
                                        int i18 = qpcVar5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wueVar2, context2);
                                        String M03 = rf6.M0(2131753257, "BoostingReduceQuantity");
                                        bf bfVar3 = alertDialog$Builder3.a;
                                        bfVar3.V = M03;
                                        bfVar3.X = pm.X2(rf6.G(i17, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i18)));
                                        alertDialog$Builder3.j(rf6.M0(2131745872, "Reduce"), new n(kp0Var, qpcVar5, (byte) 20));
                                        alertDialog$Builder3.g(rf6.M0(2131752532, "Cancel"), new qba((byte) 7));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i19 = rp0Var.d2;
                                int i20 = n48.w;
                                if (i19 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = fp0.n(rp0Var.g2);
                                p8Var.b(true);
                                boolean z7 = rp0Var.r2;
                                boolean z8 = rp0Var.q2;
                                String str3 = rp0Var.p2;
                                kp0 kp0Var2 = new kp0(rp0Var, (byte) 4);
                                kp0 kp0Var3 = new kp0(rp0Var, (byte) 5);
                                boolean j2 = fp0.j();
                                int i21 = zhf.w0;
                                if (!j2) {
                                    gg7 w1 = gg7.w1(i21);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
                                    ?? tLMethod2 = new TLMethod();
                                    ?? tLObject3 = new TLObject();
                                    l7c l7cVar = new l7c();
                                    l7cVar.only_new_subscribers = z;
                                    l7cVar.winners_are_visible = z7;
                                    l7cVar.prize_description = str3;
                                    l7cVar.until_date = n2;
                                    int i22 = l7cVar.flags;
                                    l7cVar.flags = i22 | 6;
                                    if (z8) {
                                        l7cVar.flags = i22 | 22;
                                    }
                                    l7cVar.random_id = System.currentTimeMillis();
                                    l7cVar.additional_peers = new ArrayList<>();
                                    int size6 = arrayList2.size();
                                    int i23 = 0;
                                    while (i23 < size6) {
                                        Object obj10 = arrayList2.get(i23);
                                        int i24 = i23 + 1;
                                        TLObject tLObject4 = (TLObject) obj10;
                                        if (tLObject4 instanceof iqb) {
                                            i = i24;
                                            l7cVar.additional_peers.add(w1.n1(-((iqb) tLObject4).id));
                                        } else {
                                            i = i24;
                                        }
                                        i23 = i;
                                    }
                                    l7cVar.boost_peer = w1.n1(-iqbVar.id);
                                    l7cVar.boost_peer = w1.n1(-iqbVar.id);
                                    l7cVar.currency = qpcVar3.currency;
                                    l7cVar.amount = qpcVar3.amount;
                                    int size7 = arrayList.size();
                                    int i25 = 0;
                                    while (i25 < size7) {
                                        Object obj11 = arrayList.get(i25);
                                        i25++;
                                        l7cVar.countries_iso2.add(((qjd) ((TLObject) obj11)).iso2);
                                    }
                                    tLObject3.purpose = l7cVar;
                                    tLObject3.option = qpcVar3;
                                    JSONObject u2 = cy0.u(eVar.getResourceProvider(), false);
                                    if (u2 != null) {
                                        ?? tLObject5 = new TLObject();
                                        tLMethod2.theme_params = tLObject5;
                                        tLObject5.data = u2.toString();
                                    }
                                    tLMethod2.invoice = tLObject3;
                                    connectionsManager.sendRequest(tLMethod2, new zo0(kp0Var3, w1, (Object) tLObject3, eVar, kp0Var2, (byte) 0));
                                    return;
                                }
                                gg7 w12 = gg7.w1(i21);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(zhf.w0);
                                l7c l7cVar2 = new l7c();
                                l7cVar2.only_new_subscribers = z;
                                l7cVar2.winners_are_visible = z7;
                                l7cVar2.prize_description = str3;
                                l7cVar2.until_date = n2;
                                int i26 = l7cVar2.flags;
                                l7cVar2.flags = i26 | 6;
                                if (z8) {
                                    l7cVar2.flags = i26 | 22;
                                }
                                l7cVar2.random_id = System.currentTimeMillis();
                                l7cVar2.additional_peers = new ArrayList<>();
                                int size8 = arrayList2.size();
                                int i27 = 0;
                                while (i27 < size8) {
                                    Object obj12 = arrayList2.get(i27);
                                    i27++;
                                    TLObject tLObject6 = (TLObject) obj12;
                                    if (tLObject6 instanceof iqb) {
                                        l7cVar2.additional_peers.add(w12.n1(-((iqb) tLObject6).id));
                                    }
                                }
                                l7cVar2.boost_peer = w12.n1(-iqbVar.id);
                                int size9 = arrayList.size();
                                int i28 = 0;
                                while (i28 < size9) {
                                    Object obj13 = arrayList.get(i28);
                                    i28++;
                                    l7cVar2.countries_iso2.add(((qjd) ((TLObject) obj13)).iso2);
                                }
                                ?? obj14 = new Object();
                                obj14.b = "inapp";
                                obj14.a = qpcVar3.store_product;
                                wj0.h().o(Arrays.asList(obj14.a()), new wi(l7cVar2, qpcVar3, connectionsManager2, kp0Var3, kp0Var2, eVar, (byte) 2));
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 1:
                g23 g23Var = (g23) obj3;
                k61 k61Var = (k61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, g23Var.K0, (Context) obj2);
                String M04 = rf6.M0(2131748434, null);
                bf bfVar4 = alertDialog$Builder4.a;
                bfVar4.V = M04;
                bfVar4.X = rf6.M0(2131748435, null);
                alertDialog$Builder4.j(rf6.M0(2131745552, null), new wt0(g23Var, k61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                jl3 jl3Var = (jl3) obj3;
                jl3Var.finishPreviewFragment();
                pm.i3(new dd7(jl3Var, (mf7) obj2, (qub) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public pp0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
