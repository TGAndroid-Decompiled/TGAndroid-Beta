package defpackage;

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class k29 implements b8f, c8f {
    public final q29 a;

    public k29(q29 q29Var) {
        this.a = q29Var;
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        q29 q29Var;
        dmc dmcVar;
        p45 p45Var;
        final q29 q29Var2;
        final dmc dmcVar2;
        p45 p45Var2;
        boolean z2;
        String str;
        boolean z3;
        int i;
        int i2;
        String str2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        String M0;
        int i5;
        p45 p45Var3;
        int i6;
        boolean z6;
        dmc dmcVar3;
        q29 q29Var3 = this.a;
        int i7 = q29Var3.b;
        loa loaVar = q29Var3.a;
        boolean z7 = false;
        if (q29Var3.e != null) {
            if (view instanceof p45) {
                Object obj = d3fVar.H;
                if (obj instanceof dmc) {
                    p45 p45Var4 = (p45) view;
                    dmc dmcVar4 = (dmc) obj;
                    e eVar = loaVar.a;
                    e5b e5bVar = loaVar.e;
                    g16 L = g16.L(eVar, view);
                    loaVar.N = L;
                    if (e5bVar.h()) {
                        if (!q29Var3.d) {
                            e5bVar.d().size();
                        }
                        g16 M = L.M();
                        M.b(2131231249, ki6.M0(2131753710, null), new dp1(L, (byte) 3), false);
                        M.k();
                        bm3 bm3Var = new bm3(q29Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(q29Var3.getContext());
                        bm3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(bm3Var, nqh.o(-1, -2));
                        if (e5bVar.d().size() + 1 < gj7.w1(i7).r4.F.f()) {
                            a8 a8Var = new a8(0, q29Var3.c, q29Var3.getContext(), false, false);
                            a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                            int i8 = aje.y8;
                            a8Var.c(i8, aje.z8);
                            a8Var.i(0.12f, i8);
                            a8Var.k(ki6.M0(2131749976, null), 2131231838, null);
                            a8Var.setOnClickListener(new k35(q29Var3, L, dmcVar4, (byte) 17));
                            linearLayout.addView(a8Var, nqh.o(-1, -2));
                        }
                        ArrayList d = e5bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            iqc iqcVar = (iqc) d.get(i9);
                            ?? r11 = e5bVar.e(iqcVar.collection_id).l;
                            int size2 = r11.size();
                            int i11 = z7;
                            while (true) {
                                if (i11 < size2) {
                                    Object obj2 = r11.get(i11);
                                    int i12 = i11 + 1;
                                    p45Var3 = p45Var4;
                                    if (o5b.h((dmc) obj2, dmcVar4)) {
                                        i6 = size;
                                        z6 = z8;
                                        break;
                                    }
                                    p45Var4 = p45Var3;
                                    i11 = i12;
                                } else {
                                    p45Var3 = p45Var4;
                                    i6 = size;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, q29Var3.c, q29Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            q29 q29Var4 = q29Var3;
                            a8Var2.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                            int i13 = aje.y8;
                            a8Var2.c(i13, aje.z8);
                            a8Var2.i(0.12f, i13);
                            if (iqcVar.icon != null) {
                                cn cnVar = new cn(3, i7, iqcVar.icon);
                                ImageView imageView = a8Var2.getImageView();
                                dmcVar3 = dmcVar4;
                                imageView.addOnAttachStateChangeListener(new ge(cnVar, z8 ? (byte) 1 : (byte) 0));
                                a8Var2.k(iqcVar.title, 0, cnVar);
                            } else {
                                dmcVar3 = dmcVar4;
                                a8Var2.k(iqcVar.title, 2131232171, null);
                            }
                            ArrayList arrayList = d;
                            int i14 = i6;
                            LinearLayout linearLayout2 = linearLayout;
                            dmc dmcVar5 = dmcVar3;
                            a8Var2.setOnClickListener(new jb7(q29Var4, z6, iqcVar, dmcVar5, L, (byte) 1));
                            linearLayout2.addView(a8Var2, nqh.o(-1, -2));
                            q29Var3 = q29Var4;
                            dmcVar4 = dmcVar5;
                            d = arrayList;
                            i9 = i10;
                            size = i14;
                            z8 = true;
                            z7 = false;
                            linearLayout = linearLayout2;
                            p45Var4 = p45Var3;
                        }
                        q29Var = q29Var3;
                        dmcVar = dmcVar4;
                        p45Var = p45Var4;
                        L.b(2131232061, ki6.M0(2131750275, null), new d30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        q29Var = q29Var3;
                        dmcVar = dmcVar4;
                        p45Var = p45Var4;
                    }
                    if (dmcVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (loaVar.c() && !q29Var.d && (!dmcVar.unsaved || !dmcVar.pinned_to_top)) {
                            if (dmcVar.pinned_to_top) {
                                str = null;
                                M0 = ki6.M0(2131749750, null);
                                i5 = 2131232428;
                            } else {
                                str = null;
                                M0 = ki6.M0(2131749955, null);
                                i5 = 2131232308;
                            }
                            q29 q29Var5 = q29Var;
                            int i15 = i5;
                            q29Var2 = q29Var5;
                            dmcVar2 = dmcVar;
                            p45Var2 = p45Var;
                            z2 = true;
                            L.b(i15, M0, new xx8(q29Var2, dmcVar2, p45Var2, view, (byte) 5), false);
                            L.l(2131232813, ki6.M0(2131749910, str), new h29(q29Var2, (byte) 0), dmcVar2.pinned_to_top);
                        } else {
                            q29Var2 = q29Var;
                            dmcVar2 = dmcVar;
                            p45Var2 = p45Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (loaVar.c() && q29Var2.d) {
                                L.b(2131232813, ki6.M0(2131749910, null), new h29(q29Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = dmcVar2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = gj7.w1(i7).S2 + "/nft/" + dmcVar2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (c3b.G1(i7, fj3.n(tL_starGiftUnique.owner_id))) {
                            if (c3b.I1(i7, tL_starGiftUnique)) {
                                i3 = 2131231915;
                                i4 = 2131749745;
                            } else {
                                i3 = 2131231937;
                                i4 = 2131749708;
                            }
                            L.b(i3, ki6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    dmc dmcVar6 = dmcVar2;
                                    switch (b) {
                                        case 0:
                                            q29 q29Var6 = q29Var2;
                                            p29 p29Var = new p29(q29Var6, q29Var6.getContext(), q29Var6.b, q29Var6.a.c, q29Var6.c, (byte) 0);
                                            p29Var.m2(dmcVar6, null);
                                            p29Var.E2(false);
                                            return;
                                        case 1:
                                            q29 q29Var7 = q29Var2;
                                            p29 p29Var2 = new p29(q29Var7, q29Var7.getContext(), q29Var7.b, q29Var7.a.c, q29Var7.c, (byte) 1);
                                            p29Var2.m2(dmcVar6, null);
                                            p29Var2.N1();
                                            return;
                                        default:
                                            q29 q29Var8 = q29Var2;
                                            p29 p29Var3 = new p29(q29Var8, q29Var8.getContext(), q29Var8.b, q29Var8.a.c, q29Var8.c, (byte) 2);
                                            p29Var3.m2(dmcVar6, null);
                                            p29Var3.a2();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (str2 != null) {
                            z4 = z2 ? 1 : 0;
                        } else {
                            z4 = false;
                        }
                        L.l(2131232219, ki6.M0(2131751685, str), new fw8(q29Var2, str2, (byte) 21), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = ki6.M0(2131745015, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232378, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                dmc dmcVar6 = dmcVar2;
                                switch (b2) {
                                    case 0:
                                        q29 q29Var6 = q29Var2;
                                        p29 p29Var = new p29(q29Var6, q29Var6.getContext(), q29Var6.b, q29Var6.a.c, q29Var6.c, (byte) 0);
                                        p29Var.m2(dmcVar6, null);
                                        p29Var.E2(false);
                                        return;
                                    case 1:
                                        q29 q29Var7 = q29Var2;
                                        p29 p29Var2 = new p29(q29Var7, q29Var7.getContext(), q29Var7.b, q29Var7.a.c, q29Var7.c, (byte) 1);
                                        p29Var2.m2(dmcVar6, null);
                                        p29Var2.N1();
                                        return;
                                    default:
                                        q29 q29Var8 = q29Var2;
                                        p29 p29Var3 = new p29(q29Var8, q29Var8.getContext(), q29Var8.b, q29Var8.a.c, q29Var8.c, (byte) 2);
                                        p29Var3.m2(dmcVar6, null);
                                        p29Var3.a2();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        q29Var2 = q29Var;
                        dmcVar2 = dmcVar;
                        p45Var2 = p45Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (loaVar.c() && q29Var2.d) {
                            L.b(2131232813, ki6.M0(2131749910, null), new h29(q29Var2, (byte) 3), false);
                        }
                    }
                    if (c3b.G1(i7, loaVar.c)) {
                        if (dmcVar2.unsaved) {
                            i = 2131232239;
                            i2 = 2131749847;
                        } else {
                            i = 2131231845;
                            i2 = 2131750065;
                        }
                        z = false;
                        L.b(i, ki6.M0(i2, str), new o28(q29Var2, dmcVar2, p45Var2, (byte) 27), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = dmcVar2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (fj3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == b6f.h(i7).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231919, ki6.M0(2131749784, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                dmc dmcVar6 = dmcVar2;
                                switch (b2) {
                                    case 0:
                                        q29 q29Var6 = q29Var2;
                                        p29 p29Var = new p29(q29Var6, q29Var6.getContext(), q29Var6.b, q29Var6.a.c, q29Var6.c, (byte) 0);
                                        p29Var.m2(dmcVar6, null);
                                        p29Var.E2(false);
                                        return;
                                    case 1:
                                        q29 q29Var7 = q29Var2;
                                        p29 p29Var2 = new p29(q29Var7, q29Var7.getContext(), q29Var7.b, q29Var7.a.c, q29Var7.c, (byte) 1);
                                        p29Var2.m2(dmcVar6, null);
                                        p29Var2.N1();
                                        return;
                                    default:
                                        q29 q29Var8 = q29Var2;
                                        p29 p29Var3 = new p29(q29Var8, q29Var8.getContext(), q29Var8.b, q29Var8.a.c, q29Var8.c, (byte) 2);
                                        p29Var3.m2(dmcVar6, null);
                                        p29Var3.a2();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (e5bVar.h() && q29Var2.d) {
                        L.b(2131232344, ki6.M0(2131749916, str), new o28(q29Var2, dmcVar2, L, (byte) 28), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = nm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - nm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        p45Var2.H.getImageReceiver().u0(z2);
                        z7 = z2;
                    }
                    z7 = z;
                }
            }
            z = false;
            z7 = z;
        }
        return Boolean.valueOf(z7);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        d3f d3fVar = (d3f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        q29 q29Var = this.a;
        loa loaVar = q29Var.a;
        int i = q29Var.b;
        if (q29Var.e != null) {
            Object obj3 = d3fVar.H;
            if (obj3 instanceof dmc) {
                dmc dmcVar = (dmc) obj3;
                if (q29Var.h) {
                    if (!q29Var.d && (dmcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = dmcVar.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && dmcVar.unsaved) {
                            dmcVar.unsaved = false;
                            ?? tLMethod = new TLMethod();
                            tLMethod.stargift = q29Var.e.h(dmcVar);
                            tLMethod.unsave = dmcVar.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod, null, 64);
                        }
                        if (q29Var.e.r(dmcVar, z2, true)) {
                            u41.b0(loaVar.a).Q(2131623982, 36, ki6.H(',', "GiftsPinLimit", gj7.w1(i).r4.Z1.f())).j();
                        }
                        if (!z) {
                            q29Var.f.B0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                c3b c3bVar = new c3b(q29Var.getContext(), q29Var.b, loaVar.c, q29Var.c, null);
                c3bVar.o3 = new h29(q29Var, (byte) 2);
                c3bVar.O2 = new ed8(q29Var, dmcVar, (byte) 19);
                c3bVar.m2(dmcVar, q29Var.e);
                c3bVar.show();
            }
        }
    }
}
