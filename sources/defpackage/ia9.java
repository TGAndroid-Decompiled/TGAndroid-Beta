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
public final class ia9 implements axc, bxc {
    public final pa9 a;

    public ia9(pa9 pa9Var) {
        this.a = pa9Var;
    }

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        pa9 pa9Var;
        TL_stars.SavedStarGift savedStarGift;
        u85 u85Var;
        final pa9 pa9Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        u85 u85Var2;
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
        u85 u85Var3;
        int i6;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        pa9 pa9Var3 = this.a;
        int i7 = pa9Var3.b;
        dya dyaVar = pa9Var3.a;
        boolean z7 = false;
        if (pa9Var3.e != null) {
            if (view instanceof u85) {
                Object obj = yrcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    u85 u85Var4 = (u85) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = dyaVar.a;
                    pfb pfbVar = dyaVar.e;
                    d76 L = d76.L(eVar, view);
                    dyaVar.N = L;
                    if (pfbVar.h()) {
                        if (!pa9Var3.d) {
                            pfbVar.d().size();
                        }
                        d76 M = L.M();
                        M.b(2131231249, uo6.M0(2131753710, null), new wq1(L, (byte) 3), false);
                        M.k();
                        ep3 ep3Var = new ep3(pa9Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(pa9Var3.getContext());
                        ep3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(ep3Var, eff.o(-1, -2));
                        if (pfbVar.d().size() + 1 < cq7.w1(i7).r4.G.f()) {
                            c8 c8Var = new c8(0, pa9Var3.c, pa9Var3.getContext(), false, false);
                            c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                            int i8 = d7c.y8;
                            c8Var.c(i8, d7c.z8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(uo6.M0(2131749976, null), 2131231838, null);
                            c8Var.setOnClickListener(new o75(pa9Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(c8Var, eff.o(-1, -2));
                        }
                        ArrayList d = pfbVar.d();
                        int size = d.size();
                        int i9 = 0;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ?? r11 = pfbVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i11 = z7;
                            while (true) {
                                if (i11 < size2) {
                                    Object obj2 = r11.get(i11);
                                    int i12 = i11 + 1;
                                    u85Var3 = u85Var4;
                                    if (zfb.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        i6 = size;
                                        z6 = z8;
                                        break;
                                    }
                                    u85Var4 = u85Var3;
                                    i11 = i12;
                                } else {
                                    u85Var3 = u85Var4;
                                    i6 = size;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, pa9Var3.c, pa9Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            pa9 pa9Var4 = pa9Var3;
                            c8Var2.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                            int i13 = d7c.y8;
                            c8Var2.c(i13, d7c.z8);
                            c8Var2.i(0.12f, i13);
                            if (tL_starGiftCollection.icon != null) {
                                rn rnVar = new rn(3, i7, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new ke(rnVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, rnVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, 2131232171, null);
                            }
                            ArrayList arrayList = d;
                            int i14 = i6;
                            LinearLayout linearLayout2 = linearLayout;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new ei7(pa9Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout2.addView(c8Var2, eff.o(-1, -2));
                            pa9Var3 = pa9Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            i9 = i10;
                            size = i14;
                            z8 = true;
                            z7 = false;
                            linearLayout = linearLayout2;
                            u85Var4 = u85Var3;
                        }
                        pa9Var = pa9Var3;
                        savedStarGift = savedStarGift4;
                        u85Var = u85Var4;
                        L.b(2131232061, uo6.M0(2131750275, null), new u30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        pa9Var = pa9Var3;
                        savedStarGift = savedStarGift4;
                        u85Var = u85Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (dyaVar.c() && !pa9Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = uo6.M0(2131749750, null);
                                i5 = 2131232428;
                            } else {
                                str = null;
                                M0 = uo6.M0(2131749955, null);
                                i5 = 2131232308;
                            }
                            pa9 pa9Var5 = pa9Var;
                            int i15 = i5;
                            pa9Var2 = pa9Var5;
                            savedStarGift2 = savedStarGift;
                            u85Var2 = u85Var;
                            z2 = true;
                            L.b(i15, M0, new r59(pa9Var2, savedStarGift2, u85Var2, view, (byte) 5), false);
                            L.l(2131232813, uo6.M0(2131749910, str), new fa9(pa9Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            pa9Var2 = pa9Var;
                            savedStarGift2 = savedStarGift;
                            u85Var2 = u85Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (dyaVar.c() && pa9Var2.d) {
                                L.b(2131232813, uo6.M0(2131749910, null), new fa9(pa9Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = cq7.w1(i7).S2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (ndb.G1(i7, im3.n(tL_starGiftUnique.owner_id))) {
                            if (ndb.I1(i7, tL_starGiftUnique)) {
                                i3 = 2131231915;
                                i4 = 2131749745;
                            } else {
                                i3 = 2131231937;
                                i4 = 2131749708;
                            }
                            L.b(i3, uo6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            pa9 pa9Var6 = pa9Var2;
                                            oa9 oa9Var = new oa9(pa9Var6, pa9Var6.getContext(), pa9Var6.b, pa9Var6.a.c, pa9Var6.c, (byte) 0);
                                            oa9Var.n2(savedStarGift6, null);
                                            oa9Var.E2(false);
                                            return;
                                        case 1:
                                            pa9 pa9Var7 = pa9Var2;
                                            oa9 oa9Var2 = new oa9(pa9Var7, pa9Var7.getContext(), pa9Var7.b, pa9Var7.a.c, pa9Var7.c, (byte) 1);
                                            oa9Var2.n2(savedStarGift6, null);
                                            oa9Var2.N1();
                                            return;
                                        default:
                                            pa9 pa9Var8 = pa9Var2;
                                            oa9 oa9Var3 = new oa9(pa9Var8, pa9Var8.getContext(), pa9Var8.b, pa9Var8.a.c, pa9Var8.c, (byte) 2);
                                            oa9Var3.n2(savedStarGift6, null);
                                            oa9Var3.a2();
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
                        L.l(2131232219, uo6.M0(2131751685, str), new x39(pa9Var2, str2, (byte) 21), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = uo6.M0(2131745015, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232378, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        pa9 pa9Var6 = pa9Var2;
                                        oa9 oa9Var = new oa9(pa9Var6, pa9Var6.getContext(), pa9Var6.b, pa9Var6.a.c, pa9Var6.c, (byte) 0);
                                        oa9Var.n2(savedStarGift6, null);
                                        oa9Var.E2(false);
                                        return;
                                    case 1:
                                        pa9 pa9Var7 = pa9Var2;
                                        oa9 oa9Var2 = new oa9(pa9Var7, pa9Var7.getContext(), pa9Var7.b, pa9Var7.a.c, pa9Var7.c, (byte) 1);
                                        oa9Var2.n2(savedStarGift6, null);
                                        oa9Var2.N1();
                                        return;
                                    default:
                                        pa9 pa9Var8 = pa9Var2;
                                        oa9 oa9Var3 = new oa9(pa9Var8, pa9Var8.getContext(), pa9Var8.b, pa9Var8.a.c, pa9Var8.c, (byte) 2);
                                        oa9Var3.n2(savedStarGift6, null);
                                        oa9Var3.a2();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        pa9Var2 = pa9Var;
                        savedStarGift2 = savedStarGift;
                        u85Var2 = u85Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (dyaVar.c() && pa9Var2.d) {
                            L.b(2131232813, uo6.M0(2131749910, null), new fa9(pa9Var2, (byte) 3), false);
                        }
                    }
                    if (ndb.G1(i7, dyaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232239;
                            i2 = 2131749847;
                        } else {
                            i = 2131231845;
                            i2 = 2131750065;
                        }
                        z = false;
                        L.b(i, uo6.M0(i2, str), new m98(pa9Var2, savedStarGift2, u85Var2, (byte) 27), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (im3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == yuc.h(i7).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231919, uo6.M0(2131749784, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        pa9 pa9Var6 = pa9Var2;
                                        oa9 oa9Var = new oa9(pa9Var6, pa9Var6.getContext(), pa9Var6.b, pa9Var6.a.c, pa9Var6.c, (byte) 0);
                                        oa9Var.n2(savedStarGift6, null);
                                        oa9Var.E2(false);
                                        return;
                                    case 1:
                                        pa9 pa9Var7 = pa9Var2;
                                        oa9 oa9Var2 = new oa9(pa9Var7, pa9Var7.getContext(), pa9Var7.b, pa9Var7.a.c, pa9Var7.c, (byte) 1);
                                        oa9Var2.n2(savedStarGift6, null);
                                        oa9Var2.N1();
                                        return;
                                    default:
                                        pa9 pa9Var8 = pa9Var2;
                                        oa9 oa9Var3 = new oa9(pa9Var8, pa9Var8.getContext(), pa9Var8.b, pa9Var8.a.c, pa9Var8.c, (byte) 2);
                                        oa9Var3.n2(savedStarGift6, null);
                                        oa9Var3.a2();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (pfbVar.h() && pa9Var2.d) {
                        L.b(2131232344, uo6.M0(2131749916, str), new m98(pa9Var2, savedStarGift2, L, (byte) 28), z2);
                        L.H();
                        L.u();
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
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        u85Var2.H.getImageReceiver().v0(z2);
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
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yrc yrcVar = (yrc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        pa9 pa9Var = this.a;
        dya dyaVar = pa9Var.a;
        int i = pa9Var.b;
        if (pa9Var.e != null) {
            Object obj3 = yrcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (pa9Var.h) {
                    if (!pa9Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                            tLMethod_payments_saveStarGift.stargift = pa9Var.e.h(savedStarGift);
                            tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_saveStarGift, null, 64);
                        }
                        if (pa9Var.e.r(savedStarGift, z2, true)) {
                            b61.b0(dyaVar.a).Q(2131623982, 36, uo6.H(',', "GiftsPinLimit", cq7.w1(i).r4.Y1.f())).j();
                        }
                        if (!z) {
                            pa9Var.f.B0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ndb ndbVar = new ndb(pa9Var.getContext(), pa9Var.b, dyaVar.c, pa9Var.c, null);
                ndbVar.o3 = new fa9(pa9Var, (byte) 2);
                ndbVar.O2 = new nk8(pa9Var, savedStarGift, (byte) 18);
                ndbVar.n2(savedStarGift, pa9Var.e);
                ndbVar.show();
            }
        }
    }
}
