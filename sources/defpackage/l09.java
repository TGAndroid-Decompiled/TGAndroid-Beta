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
public final class l09 implements dkc, ekc {
    public final s09 a;

    public l09(s09 s09Var) {
        this.a = s09Var;
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        s09 s09Var;
        TL_stars.SavedStarGift savedStarGift;
        k15 k15Var;
        final s09 s09Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        k15 k15Var2;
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
        k15 k15Var3;
        LinearLayout linearLayout;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        s09 s09Var3 = this.a;
        int i6 = s09Var3.b;
        ana anaVar = s09Var3.a;
        boolean z7 = false;
        if (s09Var3.e != null) {
            if (view instanceof k15) {
                Object obj = rfcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    k15 k15Var4 = (k15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = anaVar.a;
                    e4b e4bVar = anaVar.e;
                    ny5 L = ny5.L(eVar, view);
                    anaVar.J = L;
                    if (e4bVar.h()) {
                        if (!s09Var3.d) {
                            e4bVar.d().size();
                        }
                        ny5 M = L.M();
                        M.b(2131231246, ag6.M0(2131753741, null), new oo1(L, (byte) 2), false);
                        M.k();
                        rk3 rk3Var = new rk3(s09Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout2 = new LinearLayout(s09Var3.getContext());
                        rk3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z8 = true;
                        M.r(rk3Var, j0f.o(-1, -2));
                        if (e4bVar.d().size() + 1 < kh7.s1(i6).n4.B.f()) {
                            b8 b8Var = new b8(0, s09Var3.c, s09Var3.getContext(), false, false);
                            b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                            int i7 = lvb.E8;
                            b8Var.c(i7, lvb.F8);
                            b8Var.h(0.12f, i7);
                            b8Var.j(ag6.M0(2131750049, null), 2131231832, null);
                            b8Var.setOnClickListener(new d05(s09Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(b8Var, j0f.o(-1, -2));
                        }
                        ArrayList d = e4bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = e4bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    k15Var3 = k15Var4;
                                    if (o4b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        linearLayout = linearLayout2;
                                        z6 = z8;
                                        break;
                                    }
                                    k15Var4 = k15Var3;
                                    i10 = i11;
                                } else {
                                    k15Var3 = k15Var4;
                                    linearLayout = linearLayout2;
                                    z6 = false;
                                    break;
                                }
                            }
                            b8 b8Var2 = new b8(2, s09Var3.c, s09Var3.getContext(), false, false);
                            b8Var2.setChecked(z6);
                            s09 s09Var4 = s09Var3;
                            b8Var2.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                            int i12 = lvb.E8;
                            b8Var2.c(i12, lvb.F8);
                            b8Var2.h(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                em emVar = new em(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = b8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new fd(emVar, z8 ? (byte) 1 : (byte) 0));
                                b8Var2.j(tL_starGiftCollection.title, 0, emVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                b8Var2.j(tL_starGiftCollection.title, 2131232164, null);
                            }
                            ArrayList arrayList = d;
                            int i13 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            b8Var2.setOnClickListener(new s97(s09Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(b8Var2, j0f.o(-1, -2));
                            linearLayout2 = linearLayout;
                            s09Var3 = s09Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = i13;
                            i8 = i9;
                            k15Var4 = k15Var3;
                            z8 = true;
                            z7 = false;
                        }
                        s09Var = s09Var3;
                        savedStarGift = savedStarGift4;
                        k15Var = k15Var4;
                        L.b(2131232054, ag6.M0(2131750348, null), new a20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        s09Var = s09Var3;
                        savedStarGift = savedStarGift4;
                        k15Var = k15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (anaVar.c() && !s09Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ag6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str = null;
                                M0 = ag6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            s09 s09Var5 = s09Var;
                            int i14 = i5;
                            s09Var2 = s09Var5;
                            savedStarGift2 = savedStarGift;
                            k15Var2 = k15Var;
                            z2 = true;
                            L.b(i14, M0, new bw8(s09Var2, savedStarGift2, k15Var2, view, (byte) 5), false);
                            L.l(2131232805, ag6.M0(2131749983, str), new i09(s09Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            s09Var2 = s09Var;
                            savedStarGift2 = savedStarGift;
                            k15Var2 = k15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (anaVar.c() && s09Var2.d) {
                                L.b(2131232805, ag6.M0(2131749983, null), new i09(s09Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = kh7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (d2b.B1(i6, uh3.n(tL_starGiftUnique.owner_id))) {
                            if (d2b.D1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749817;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749780;
                            }
                            L.b(i3, ag6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            s09 s09Var6 = s09Var2;
                                            r09 r09Var = new r09(s09Var6, s09Var6.getContext(), s09Var6.b, s09Var6.a.c, s09Var6.c, (byte) 0);
                                            r09Var.i2(savedStarGift6, null);
                                            r09Var.v2(false);
                                            return;
                                        case 1:
                                            s09 s09Var7 = s09Var2;
                                            r09 r09Var2 = new r09(s09Var7, s09Var7.getContext(), s09Var7.b, s09Var7.a.c, s09Var7.c, (byte) 1);
                                            r09Var2.i2(savedStarGift6, null);
                                            r09Var2.I1();
                                            return;
                                        default:
                                            s09 s09Var8 = s09Var2;
                                            r09 r09Var3 = new r09(s09Var8, s09Var8.getContext(), s09Var8.b, s09Var8.a.c, s09Var8.c, (byte) 2);
                                            r09Var3.i2(savedStarGift6, null);
                                            r09Var3.V1();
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
                        L.l(2131232212, ag6.M0(2131751719, str), new qy8(s09Var2, str2, (byte) 3), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = ag6.M0(2131745131, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        s09 s09Var6 = s09Var2;
                                        r09 r09Var = new r09(s09Var6, s09Var6.getContext(), s09Var6.b, s09Var6.a.c, s09Var6.c, (byte) 0);
                                        r09Var.i2(savedStarGift6, null);
                                        r09Var.v2(false);
                                        return;
                                    case 1:
                                        s09 s09Var7 = s09Var2;
                                        r09 r09Var2 = new r09(s09Var7, s09Var7.getContext(), s09Var7.b, s09Var7.a.c, s09Var7.c, (byte) 1);
                                        r09Var2.i2(savedStarGift6, null);
                                        r09Var2.I1();
                                        return;
                                    default:
                                        s09 s09Var8 = s09Var2;
                                        r09 r09Var3 = new r09(s09Var8, s09Var8.getContext(), s09Var8.b, s09Var8.a.c, s09Var8.c, (byte) 2);
                                        r09Var3.i2(savedStarGift6, null);
                                        r09Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        s09Var2 = s09Var;
                        savedStarGift2 = savedStarGift;
                        k15Var2 = k15Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (anaVar.c() && s09Var2.d) {
                            L.b(2131232805, ag6.M0(2131749983, null), new i09(s09Var2, (byte) 3), false);
                        }
                    }
                    if (d2b.B1(i6, anaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, ag6.M0(i2, str), new bc8(s09Var2, savedStarGift2, k15Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (uh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == nic.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, ag6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        s09 s09Var6 = s09Var2;
                                        r09 r09Var = new r09(s09Var6, s09Var6.getContext(), s09Var6.b, s09Var6.a.c, s09Var6.c, (byte) 0);
                                        r09Var.i2(savedStarGift6, null);
                                        r09Var.v2(false);
                                        return;
                                    case 1:
                                        s09 s09Var7 = s09Var2;
                                        r09 r09Var2 = new r09(s09Var7, s09Var7.getContext(), s09Var7.b, s09Var7.a.c, s09Var7.c, (byte) 1);
                                        r09Var2.i2(savedStarGift6, null);
                                        r09Var2.I1();
                                        return;
                                    default:
                                        s09 s09Var8 = s09Var2;
                                        r09 r09Var3 = new r09(s09Var8, s09Var8.getContext(), s09Var8.b, s09Var8.a.c, s09Var8.c, (byte) 2);
                                        r09Var3.i2(savedStarGift6, null);
                                        r09Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (e4bVar.h() && s09Var2.d) {
                        L.b(2131232337, ag6.M0(2131749989, str), new bc8(s09Var2, savedStarGift2, L, (byte) 18), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.R = z2;
                        Point point = pl.q;
                        int min = Math.min(point.x, point.y);
                        L.T = min - pl.M(32.0f);
                        L.U = (int) (min * 0.6f);
                        L.f0 = z2;
                        L.n0 = z2;
                        L.c0();
                        k15Var2.E.getImageReceiver().w0(z2);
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
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        s09 s09Var = this.a;
        ana anaVar = s09Var.a;
        int i = s09Var.b;
        if (s09Var.e != null) {
            Object obj3 = rfcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (s09Var.h) {
                    if (!s09Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = s09Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (s09Var.e.r(savedStarGift, z2, true)) {
                            c41.b0(anaVar.a).Q(2131623982, 36, ag6.H(',', "GiftsPinLimit", kh7.s1(i).n4.U1.f())).j();
                        }
                        if (!z) {
                            s09Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                d2b d2bVar = new d2b(s09Var.getContext(), s09Var.b, anaVar.c, s09Var.c, null);
                d2bVar.e3 = new i09(s09Var, (byte) 2);
                d2bVar.I2 = new ue8(s09Var, savedStarGift, (byte) 15);
                d2bVar.i2(savedStarGift, s09Var.e);
                d2bVar.show();
            }
        }
    }
}
