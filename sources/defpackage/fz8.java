package defpackage;

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class fz8 implements oic, pic {
    public final kz8 a;

    public fz8(kz8 kz8Var) {
        this.a = kz8Var;
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        kz8 kz8Var;
        TL_stars.SavedStarGift savedStarGift;
        b15 b15Var;
        final kz8 kz8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        b15 b15Var2;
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
        String str3;
        String M0;
        int i5;
        b15 b15Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        kz8 kz8Var3 = this.a;
        int i6 = kz8Var3.b;
        rla rlaVar = kz8Var3.a;
        boolean z7 = false;
        if (kz8Var3.e != null) {
            if (view instanceof b15) {
                Object obj = cecVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    b15 b15Var4 = (b15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = rlaVar.a;
                    s2b s2bVar = rlaVar.e;
                    cy5 L = cy5.L(eVar, view);
                    rlaVar.J = L;
                    if (s2bVar.h()) {
                        if (!kz8Var3.d) {
                            s2bVar.d().size();
                        }
                        cy5 M = L.M();
                        M.b(2131231246, pf6.M0(2131753741, null), new wo1(L, (byte) 2), false);
                        M.k();
                        rk3 rk3Var = new rk3(kz8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout = new LinearLayout(kz8Var3.getContext());
                        rk3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(rk3Var, tye.o(-1, -2));
                        if (s2bVar.d().size() + 1 < zg7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, kz8Var3.c, kz8Var3.getContext(), false, false);
                            a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                            int i7 = xtb.E8;
                            a8Var.c(i7, xtb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(pf6.M0(2131750049, null), 2131231832, null);
                            a8Var.setOnClickListener(new uz4(kz8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, tye.o(-1, -2));
                        }
                        ArrayList d = s2bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r9 = s2bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r9.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r9.get(i10);
                                    int i11 = i10 + 1;
                                    b15Var3 = b15Var4;
                                    if (c3b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        z6 = z8;
                                        break;
                                    }
                                    b15Var4 = b15Var3;
                                    i10 = i11;
                                } else {
                                    b15Var3 = b15Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, kz8Var3.c, kz8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            kz8 kz8Var4 = kz8Var3;
                            a8Var2.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                            int i12 = xtb.E8;
                            a8Var2.c(i12, xtb.F8);
                            a8Var2.h(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                dm dmVar = new dm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new ed(dmVar, z8 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, dmVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, 2131232164, null);
                            }
                            ArrayList arrayList = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z9 = z6;
                            LinearLayout linearLayout2 = linearLayout;
                            a8Var2.setOnClickListener(new h97(kz8Var4, z9, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout2.addView(a8Var2, tye.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            z8 = true;
                            z7 = false;
                            kz8Var3 = kz8Var4;
                            linearLayout = linearLayout2;
                            b15Var4 = b15Var3;
                        }
                        kz8Var = kz8Var3;
                        savedStarGift = savedStarGift4;
                        b15Var = b15Var4;
                        L.b(2131232054, pf6.M0(2131750348, null), new z10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        kz8Var = kz8Var3;
                        savedStarGift = savedStarGift4;
                        b15Var = b15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (rlaVar.c() && !kz8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = pf6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str3 = null;
                                M0 = pf6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            int i13 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            kz8Var2 = kz8Var;
                            b15Var2 = b15Var;
                            z2 = true;
                            L.b(i13, M0, new vu8(kz8Var2, savedStarGift2, b15Var2, view, (byte) 5), false);
                            L.l(2131232801, pf6.M0(2131749983, str), new az8(kz8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            kz8Var2 = kz8Var;
                            savedStarGift2 = savedStarGift;
                            b15Var2 = b15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (rlaVar.c() && kz8Var2.d) {
                                L.b(2131232801, pf6.M0(2131749983, null), new az8(kz8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = zg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (q0b.B1(i6, uh3.n(tL_starGiftUnique.owner_id))) {
                            if (q0b.D1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749817;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749780;
                            }
                            L.b(i3, pf6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            kz8 kz8Var5 = kz8Var2;
                                            jz8 jz8Var = new jz8(kz8Var5, kz8Var5.getContext(), kz8Var5.b, kz8Var5.a.c, kz8Var5.c, (byte) 0);
                                            jz8Var.i2(savedStarGift7, null);
                                            jz8Var.v2(false);
                                            return;
                                        case 1:
                                            kz8 kz8Var6 = kz8Var2;
                                            jz8 jz8Var2 = new jz8(kz8Var6, kz8Var6.getContext(), kz8Var6.b, kz8Var6.a.c, kz8Var6.c, (byte) 1);
                                            jz8Var2.i2(savedStarGift7, null);
                                            jz8Var2.I1();
                                            return;
                                        default:
                                            kz8 kz8Var7 = kz8Var2;
                                            jz8 jz8Var3 = new jz8(kz8Var7, kz8Var7.getContext(), kz8Var7.b, kz8Var7.a.c, kz8Var7.c, (byte) 2);
                                            jz8Var3.i2(savedStarGift7, null);
                                            jz8Var3.V1();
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
                        L.l(2131232212, pf6.M0(2131751719, str), new ns8(kz8Var2, str2, (byte) 23), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = pf6.M0(2131745174, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        kz8 kz8Var5 = kz8Var2;
                                        jz8 jz8Var = new jz8(kz8Var5, kz8Var5.getContext(), kz8Var5.b, kz8Var5.a.c, kz8Var5.c, (byte) 0);
                                        jz8Var.i2(savedStarGift7, null);
                                        jz8Var.v2(false);
                                        return;
                                    case 1:
                                        kz8 kz8Var6 = kz8Var2;
                                        jz8 jz8Var2 = new jz8(kz8Var6, kz8Var6.getContext(), kz8Var6.b, kz8Var6.a.c, kz8Var6.c, (byte) 1);
                                        jz8Var2.i2(savedStarGift7, null);
                                        jz8Var2.I1();
                                        return;
                                    default:
                                        kz8 kz8Var7 = kz8Var2;
                                        jz8 jz8Var3 = new jz8(kz8Var7, kz8Var7.getContext(), kz8Var7.b, kz8Var7.a.c, kz8Var7.c, (byte) 2);
                                        jz8Var3.i2(savedStarGift7, null);
                                        jz8Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        kz8Var2 = kz8Var;
                        savedStarGift2 = savedStarGift;
                        b15Var2 = b15Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (rlaVar.c() && kz8Var2.d) {
                            L.b(2131232801, pf6.M0(2131749983, null), new az8(kz8Var2, (byte) 3), false);
                        }
                    }
                    if (q0b.B1(i6, rlaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, pf6.M0(i2, str), new bb8(kz8Var2, savedStarGift2, b15Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (uh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == ygc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, pf6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        kz8 kz8Var5 = kz8Var2;
                                        jz8 jz8Var = new jz8(kz8Var5, kz8Var5.getContext(), kz8Var5.b, kz8Var5.a.c, kz8Var5.c, (byte) 0);
                                        jz8Var.i2(savedStarGift7, null);
                                        jz8Var.v2(false);
                                        return;
                                    case 1:
                                        kz8 kz8Var6 = kz8Var2;
                                        jz8 jz8Var2 = new jz8(kz8Var6, kz8Var6.getContext(), kz8Var6.b, kz8Var6.a.c, kz8Var6.c, (byte) 1);
                                        jz8Var2.i2(savedStarGift7, null);
                                        jz8Var2.I1();
                                        return;
                                    default:
                                        kz8 kz8Var7 = kz8Var2;
                                        jz8 jz8Var3 = new jz8(kz8Var7, kz8Var7.getContext(), kz8Var7.b, kz8Var7.a.c, kz8Var7.c, (byte) 2);
                                        jz8Var3.i2(savedStarGift7, null);
                                        jz8Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (s2bVar.h() && kz8Var2.d) {
                        L.b(2131232337, pf6.M0(2131749989, str), new bb8(kz8Var2, savedStarGift2, L, (byte) 16), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = ol.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - ol.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        b15Var2.E.getImageReceiver().w0(z2);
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
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        kz8 kz8Var = this.a;
        rla rlaVar = kz8Var.a;
        int i = kz8Var.b;
        if (kz8Var.e != null) {
            Object obj3 = cecVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (kz8Var.h) {
                    if (!kz8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = kz8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (kz8Var.e.q(savedStarGift, z2, true)) {
                            b41.b0(rlaVar.a).Q(2131623982, 36, pf6.H(',', "GiftsPinLimit", zg7.s1(i).l4.S1.f())).j();
                        }
                        if (!z) {
                            kz8Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                q0b q0bVar = new q0b(kz8Var.getContext(), kz8Var.b, rlaVar.c, kz8Var.c, null);
                q0bVar.e3 = new az8(kz8Var, (byte) 2);
                q0bVar.I2 = new md8(kz8Var, savedStarGift, (byte) 15);
                q0bVar.i2(savedStarGift, kz8Var.e);
                q0bVar.show();
            }
        }
    }
}
