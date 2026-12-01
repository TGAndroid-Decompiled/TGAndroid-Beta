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
public final class ny8 implements qhc, rhc {
    public final sy8 a;

    public ny8(sy8 sy8Var) {
        this.a = sy8Var;
    }

    @Override
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        sy8 sy8Var;
        TL_stars.SavedStarGift savedStarGift;
        h05 h05Var;
        final sy8 sy8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        h05 h05Var2;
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
        h05 h05Var3;
        LinearLayout linearLayout;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        sy8 sy8Var3 = this.a;
        int i6 = sy8Var3.b;
        bla blaVar = sy8Var3.a;
        boolean z7 = false;
        if (sy8Var3.e != null) {
            if (view instanceof h05) {
                Object obj = fdcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    h05 h05Var4 = (h05) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = blaVar.a;
                    x1b x1bVar = blaVar.e;
                    ix5 L = ix5.L(eVar, view);
                    blaVar.J = L;
                    if (x1bVar.h()) {
                        if (!sy8Var3.d) {
                            x1bVar.d().size();
                        }
                        ix5 M = L.M();
                        M.b(2131231246, ve6.M0(2131753741, null), new jo1(L, (byte) 2), false);
                        M.k();
                        yj3 yj3Var = new yj3(sy8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout2 = new LinearLayout(sy8Var3.getContext());
                        yj3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z8 = true;
                        M.r(yj3Var, uxe.o(-1, -2));
                        if (x1bVar.d().size() + 1 < fg7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, sy8Var3.c, sy8Var3.getContext(), false, false);
                            a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i7 = ctb.E8;
                            a8Var.c(i7, ctb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(ve6.M0(2131750049, null), 2131231832, null);
                            a8Var.setOnClickListener(new az4(sy8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(a8Var, uxe.o(-1, -2));
                        }
                        ArrayList d = x1bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = x1bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    h05Var3 = h05Var4;
                                    if (i2b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        linearLayout = linearLayout2;
                                        z6 = z8;
                                        break;
                                    }
                                    h05Var4 = h05Var3;
                                    i10 = i11;
                                } else {
                                    h05Var3 = h05Var4;
                                    linearLayout = linearLayout2;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, sy8Var3.c, sy8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            sy8 sy8Var4 = sy8Var3;
                            a8Var2.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i12 = ctb.E8;
                            a8Var2.c(i12, ctb.F8);
                            a8Var2.h(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                vl vlVar = new vl(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new wc(vlVar, z8 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, vlVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, 2131232164, null);
                            }
                            ArrayList arrayList = d;
                            int i13 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            a8Var2.setOnClickListener(new o87(sy8Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(a8Var2, uxe.o(-1, -2));
                            linearLayout2 = linearLayout;
                            sy8Var3 = sy8Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = i13;
                            i8 = i9;
                            h05Var4 = h05Var3;
                            z8 = true;
                            z7 = false;
                        }
                        sy8Var = sy8Var3;
                        savedStarGift = savedStarGift4;
                        h05Var = h05Var4;
                        L.b(2131232054, ve6.M0(2131750348, null), new m10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        sy8Var = sy8Var3;
                        savedStarGift = savedStarGift4;
                        h05Var = h05Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (blaVar.c() && !sy8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ve6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str = null;
                                M0 = ve6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            sy8 sy8Var5 = sy8Var;
                            int i14 = i5;
                            sy8Var2 = sy8Var5;
                            savedStarGift2 = savedStarGift;
                            h05Var2 = h05Var;
                            z2 = true;
                            L.b(i14, M0, new du8(sy8Var2, savedStarGift2, h05Var2, view, (byte) 5), false);
                            L.l(2131232800, ve6.M0(2131749983, str), new iy8(sy8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            sy8Var2 = sy8Var;
                            savedStarGift2 = savedStarGift;
                            h05Var2 = h05Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (blaVar.c() && sy8Var2.d) {
                                L.b(2131232800, ve6.M0(2131749983, null), new iy8(sy8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = fg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (wza.B1(i6, bh3.n(tL_starGiftUnique.owner_id))) {
                            if (wza.D1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749817;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749780;
                            }
                            L.b(i3, ve6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            sy8 sy8Var6 = sy8Var2;
                                            ry8 ry8Var = new ry8(sy8Var6, sy8Var6.getContext(), sy8Var6.b, sy8Var6.a.c, sy8Var6.c, (byte) 0);
                                            ry8Var.i2(savedStarGift6, null);
                                            ry8Var.v2(false);
                                            return;
                                        case 1:
                                            sy8 sy8Var7 = sy8Var2;
                                            ry8 ry8Var2 = new ry8(sy8Var7, sy8Var7.getContext(), sy8Var7.b, sy8Var7.a.c, sy8Var7.c, (byte) 1);
                                            ry8Var2.i2(savedStarGift6, null);
                                            ry8Var2.I1();
                                            return;
                                        default:
                                            sy8 sy8Var8 = sy8Var2;
                                            ry8 ry8Var3 = new ry8(sy8Var8, sy8Var8.getContext(), sy8Var8.b, sy8Var8.a.c, sy8Var8.c, (byte) 2);
                                            ry8Var3.i2(savedStarGift6, null);
                                            ry8Var3.V1();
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
                        L.l(2131232212, ve6.M0(2131751719, str), new is8(sy8Var2, str2, (byte) 22), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = ve6.M0(2131745179, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        sy8 sy8Var6 = sy8Var2;
                                        ry8 ry8Var = new ry8(sy8Var6, sy8Var6.getContext(), sy8Var6.b, sy8Var6.a.c, sy8Var6.c, (byte) 0);
                                        ry8Var.i2(savedStarGift6, null);
                                        ry8Var.v2(false);
                                        return;
                                    case 1:
                                        sy8 sy8Var7 = sy8Var2;
                                        ry8 ry8Var2 = new ry8(sy8Var7, sy8Var7.getContext(), sy8Var7.b, sy8Var7.a.c, sy8Var7.c, (byte) 1);
                                        ry8Var2.i2(savedStarGift6, null);
                                        ry8Var2.I1();
                                        return;
                                    default:
                                        sy8 sy8Var8 = sy8Var2;
                                        ry8 ry8Var3 = new ry8(sy8Var8, sy8Var8.getContext(), sy8Var8.b, sy8Var8.a.c, sy8Var8.c, (byte) 2);
                                        ry8Var3.i2(savedStarGift6, null);
                                        ry8Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        sy8Var2 = sy8Var;
                        savedStarGift2 = savedStarGift;
                        h05Var2 = h05Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (blaVar.c() && sy8Var2.d) {
                            L.b(2131232800, ve6.M0(2131749983, null), new iy8(sy8Var2, (byte) 3), false);
                        }
                    }
                    if (wza.B1(i6, blaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, ve6.M0(i2, str), new pa8(sy8Var2, savedStarGift2, h05Var2, (byte) 16), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (bh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == bgc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, ve6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        sy8 sy8Var6 = sy8Var2;
                                        ry8 ry8Var = new ry8(sy8Var6, sy8Var6.getContext(), sy8Var6.b, sy8Var6.a.c, sy8Var6.c, (byte) 0);
                                        ry8Var.i2(savedStarGift6, null);
                                        ry8Var.v2(false);
                                        return;
                                    case 1:
                                        sy8 sy8Var7 = sy8Var2;
                                        ry8 ry8Var2 = new ry8(sy8Var7, sy8Var7.getContext(), sy8Var7.b, sy8Var7.a.c, sy8Var7.c, (byte) 1);
                                        ry8Var2.i2(savedStarGift6, null);
                                        ry8Var2.I1();
                                        return;
                                    default:
                                        sy8 sy8Var8 = sy8Var2;
                                        ry8 ry8Var3 = new ry8(sy8Var8, sy8Var8.getContext(), sy8Var8.b, sy8Var8.a.c, sy8Var8.c, (byte) 2);
                                        ry8Var3.i2(savedStarGift6, null);
                                        ry8Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (x1bVar.h() && sy8Var2.d) {
                        L.b(2131232337, ve6.M0(2131749989, str), new pa8(sy8Var2, savedStarGift2, L, (byte) 15), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = gl.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - gl.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        h05Var2.E.getImageReceiver().w0(z2);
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
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fdc fdcVar = (fdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        sy8 sy8Var = this.a;
        bla blaVar = sy8Var.a;
        int i = sy8Var.b;
        if (sy8Var.e != null) {
            Object obj3 = fdcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (sy8Var.h) {
                    if (!sy8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = sy8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (sy8Var.e.q(savedStarGift, z2, true)) {
                            p31.b0(blaVar.a).Q(2131623982, 36, ve6.H(',', "GiftsPinLimit", fg7.s1(i).l4.S1.f())).j();
                        }
                        if (!z) {
                            sy8Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                wza wzaVar = new wza(sy8Var.getContext(), sy8Var.b, blaVar.c, sy8Var.c, null);
                wzaVar.e3 = new iy8(sy8Var, (byte) 2);
                wzaVar.I2 = new vc8(sy8Var, savedStarGift, (byte) 15);
                wzaVar.i2(savedStarGift, sy8Var.e);
                wzaVar.show();
            }
        }
    }
}
