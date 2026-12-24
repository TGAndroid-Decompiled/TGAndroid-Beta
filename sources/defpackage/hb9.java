package defpackage;

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.e;
public final class hb9 implements iyc, jyc {
    public final ob9 a;

    public hb9(ob9 ob9Var) {
        this.a = ob9Var;
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        ob9 ob9Var;
        final TL_stars.SavedStarGift savedStarGift;
        w85 w85Var;
        final ob9 ob9Var2;
        w85 w85Var2;
        String str;
        boolean z2;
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
        w85 w85Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift2;
        ob9 ob9Var3 = this.a;
        int i6 = ob9Var3.b;
        dza dzaVar = ob9Var3.a;
        boolean z7 = false;
        if (ob9Var3.e != null) {
            if (view instanceof w85) {
                Object obj = htcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    w85 w85Var4 = (w85) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = dzaVar.a;
                    ogb ogbVar = dzaVar.e;
                    g76 L = g76.L(eVar, view);
                    dzaVar.N = L;
                    if (ogbVar.h()) {
                        if (!ob9Var3.d) {
                            ogbVar.d().size();
                        }
                        g76 M = L.M();
                        M.b(2131231249, xo6.M0(2131753710, null), new yq1(L, (byte) 2), false);
                        M.k();
                        gp3 gp3Var = new gp3(ob9Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(ob9Var3.getContext());
                        gp3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(gp3Var, mgf.o(-1, -2));
                        if (ogbVar.d().size() + 1 < pq7.v1(i6).r4.G.f()) {
                            c8 c8Var = new c8(0, ob9Var3.c, ob9Var3.getContext(), false, false);
                            c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                            int i7 = l8c.y8;
                            c8Var.c(i7, l8c.z8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(xo6.M0(2131749977, null), 2131231838, null);
                            c8Var.setOnClickListener(new r75(ob9Var3, L, savedStarGift3, (byte) 17));
                            linearLayout.addView(c8Var, mgf.o(-1, -2));
                        }
                        ArrayList d = ogbVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = ogbVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    w85Var3 = w85Var4;
                                    if (ygb.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                        z6 = z8;
                                        break;
                                    }
                                    w85Var4 = w85Var3;
                                    i10 = i11;
                                } else {
                                    w85Var3 = w85Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, ob9Var3.c, ob9Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            ob9 ob9Var4 = ob9Var3;
                            c8Var2.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                            int i12 = l8c.y8;
                            c8Var2.c(i12, l8c.z8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                rn rnVar = new rn(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new ke(rnVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, rnVar);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, 2131232171, null);
                            }
                            ArrayList arrayList = d;
                            LinearLayout linearLayout2 = linearLayout;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new si7(ob9Var4, z6, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout2.addView(c8Var2, mgf.o(-1, -2));
                            linearLayout = linearLayout2;
                            savedStarGift3 = savedStarGift4;
                            ob9Var3 = ob9Var4;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            w85Var4 = w85Var3;
                            z8 = true;
                            z7 = false;
                        }
                        ob9Var = ob9Var3;
                        savedStarGift = savedStarGift3;
                        w85Var = w85Var4;
                        L.b(2131232061, xo6.M0(2131750276, null), new u30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        ob9Var = ob9Var3;
                        savedStarGift = savedStarGift3;
                        w85Var = w85Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (dzaVar.c() && !ob9Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = xo6.M0(2131749751, null);
                                i5 = 2131232428;
                            } else {
                                str = null;
                                M0 = xo6.M0(2131749956, null);
                                i5 = 2131232308;
                            }
                            ob9 ob9Var5 = ob9Var;
                            int i13 = i5;
                            ob9Var2 = ob9Var5;
                            w85Var2 = w85Var;
                            L.b(i13, M0, new q69(ob9Var2, savedStarGift, w85Var2, view, (byte) 5), false);
                            L.l(2131232813, xo6.M0(2131749911, str), new eb9(ob9Var2, (byte) 0), savedStarGift.pinned_to_top);
                        } else {
                            ob9Var2 = ob9Var;
                            w85Var2 = w85Var;
                            str = null;
                            if (dzaVar.c() && ob9Var2.d) {
                                L.b(2131232813, xo6.M0(2131749911, null), new eb9(ob9Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = pq7.v1(i6).S2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (meb.G1(i6, km3.n(tL_starGiftUnique.owner_id))) {
                            if (meb.I1(i6, tL_starGiftUnique)) {
                                i3 = 2131231915;
                                i4 = 2131749746;
                            } else {
                                i3 = 2131231937;
                                i4 = 2131749709;
                            }
                            L.b(i3, xo6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b) {
                                        case 0:
                                            ob9 ob9Var6 = ob9Var2;
                                            nb9 nb9Var = new nb9(ob9Var6, ob9Var6.getContext(), ob9Var6.b, ob9Var6.a.c, ob9Var6.c, (byte) 0);
                                            nb9Var.n2(savedStarGift5, null);
                                            nb9Var.E2(false);
                                            return;
                                        case 1:
                                            ob9 ob9Var7 = ob9Var2;
                                            nb9 nb9Var2 = new nb9(ob9Var7, ob9Var7.getContext(), ob9Var7.b, ob9Var7.a.c, ob9Var7.c, (byte) 1);
                                            nb9Var2.n2(savedStarGift5, null);
                                            nb9Var2.N1();
                                            return;
                                        default:
                                            ob9 ob9Var8 = ob9Var2;
                                            nb9 nb9Var3 = new nb9(ob9Var8, ob9Var8.getContext(), ob9Var8.b, ob9Var8.a.c, ob9Var8.c, (byte) 2);
                                            nb9Var3.n2(savedStarGift5, null);
                                            nb9Var3.a2();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (str2 != null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.l(2131232219, xo6.M0(2131751685, str), new l49(ob9Var2, str2, (byte) 24), z4);
                        if (str2 != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        L.l(2131232378, xo6.M0(2131745012, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        ob9 ob9Var6 = ob9Var2;
                                        nb9 nb9Var = new nb9(ob9Var6, ob9Var6.getContext(), ob9Var6.b, ob9Var6.a.c, ob9Var6.c, (byte) 0);
                                        nb9Var.n2(savedStarGift5, null);
                                        nb9Var.E2(false);
                                        return;
                                    case 1:
                                        ob9 ob9Var7 = ob9Var2;
                                        nb9 nb9Var2 = new nb9(ob9Var7, ob9Var7.getContext(), ob9Var7.b, ob9Var7.a.c, ob9Var7.c, (byte) 1);
                                        nb9Var2.n2(savedStarGift5, null);
                                        nb9Var2.N1();
                                        return;
                                    default:
                                        ob9 ob9Var8 = ob9Var2;
                                        nb9 nb9Var3 = new nb9(ob9Var8, ob9Var8.getContext(), ob9Var8.b, ob9Var8.a.c, ob9Var8.c, (byte) 2);
                                        nb9Var3.n2(savedStarGift5, null);
                                        nb9Var3.a2();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        ob9Var2 = ob9Var;
                        w85Var2 = w85Var;
                        str = null;
                        if (dzaVar.c() && ob9Var2.d) {
                            L.b(2131232813, xo6.M0(2131749911, null), new eb9(ob9Var2, (byte) 3), false);
                        }
                    }
                    if (meb.G1(i6, dzaVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = 2131232239;
                            i2 = 2131749848;
                        } else {
                            i = 2131231845;
                            i2 = 2131750066;
                        }
                        z = false;
                        L.b(i, xo6.M0(i2, str), new r98(ob9Var2, savedStarGift, w85Var2, (byte) 28), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (km3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == hwc.h(i6).e()) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231919, xo6.M0(2131749785, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        ob9 ob9Var6 = ob9Var2;
                                        nb9 nb9Var = new nb9(ob9Var6, ob9Var6.getContext(), ob9Var6.b, ob9Var6.a.c, ob9Var6.c, (byte) 0);
                                        nb9Var.n2(savedStarGift5, null);
                                        nb9Var.E2(false);
                                        return;
                                    case 1:
                                        ob9 ob9Var7 = ob9Var2;
                                        nb9 nb9Var2 = new nb9(ob9Var7, ob9Var7.getContext(), ob9Var7.b, ob9Var7.a.c, ob9Var7.c, (byte) 1);
                                        nb9Var2.n2(savedStarGift5, null);
                                        nb9Var2.N1();
                                        return;
                                    default:
                                        ob9 ob9Var8 = ob9Var2;
                                        nb9 nb9Var3 = new nb9(ob9Var8, ob9Var8.getContext(), ob9Var8.b, ob9Var8.a.c, ob9Var8.c, (byte) 2);
                                        nb9Var3.n2(savedStarGift5, null);
                                        nb9Var3.a2();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (ogbVar.h() && ob9Var2.d) {
                        z2 = true;
                        L.b(2131232344, xo6.M0(2131749917, str), new r98(ob9Var2, savedStarGift, L, (byte) 29), true);
                        L.H();
                        L.u();
                    } else {
                        z2 = true;
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = cn.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - cn.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        w85Var2.H.getImageReceiver().v0(true);
                        z7 = true;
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
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        htc htcVar = (htc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ob9 ob9Var = this.a;
        dza dzaVar = ob9Var.a;
        int i = ob9Var.b;
        if (ob9Var.e != null) {
            Object obj3 = htcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (ob9Var.h) {
                    if (!ob9Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                            tLMethod_payments_saveStarGift.stargift = ob9Var.e.h(savedStarGift);
                            tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_saveStarGift, null, 64);
                        }
                        if (ob9Var.e.r(savedStarGift, z2, true)) {
                            d61.b0(dzaVar.a).Q(2131623982, 36, xo6.H(',', "GiftsPinLimit", pq7.v1(i).r4.Y1.f())).j();
                        }
                        if (!z) {
                            ob9Var.f.B0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                meb mebVar = new meb(ob9Var.getContext(), ob9Var.b, dzaVar.c, ob9Var.c, null);
                mebVar.o3 = new eb9(ob9Var, (byte) 2);
                mebVar.O2 = new ol8(ob9Var, savedStarGift, (byte) 18);
                mebVar.n2(savedStarGift, ob9Var.e);
                mebVar.show();
            }
        }
    }
}
