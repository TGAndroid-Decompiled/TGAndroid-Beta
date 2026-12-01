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
public final class ky8 implements nhc, ohc {
    public final py8 a;

    public ky8(py8 py8Var) {
        this.a = py8Var;
    }

    @Override
    public final Boolean e(cdc cdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        py8 py8Var;
        TL_stars.SavedStarGift savedStarGift;
        g05 g05Var;
        final py8 py8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        g05 g05Var2;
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
        g05 g05Var3;
        LinearLayout linearLayout;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        py8 py8Var3 = this.a;
        int i6 = py8Var3.b;
        yka ykaVar = py8Var3.a;
        boolean z7 = false;
        if (py8Var3.e != null) {
            if (view instanceof g05) {
                Object obj = cdcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    g05 g05Var4 = (g05) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = ykaVar.a;
                    u1b u1bVar = ykaVar.e;
                    hx5 L = hx5.L(eVar, view);
                    ykaVar.J = L;
                    if (u1bVar.h()) {
                        if (!py8Var3.d) {
                            u1bVar.d().size();
                        }
                        hx5 M = L.M();
                        M.b(2131231246, ue6.M0(2131753741, null), new jo1(L, (byte) 2), false);
                        M.k();
                        yj3 yj3Var = new yj3(py8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout2 = new LinearLayout(py8Var3.getContext());
                        yj3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z8 = true;
                        M.r(yj3Var, rxe.o(-1, -2));
                        if (u1bVar.d().size() + 1 < fg7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, py8Var3.c, py8Var3.getContext(), false, false);
                            a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i7 = zsb.E8;
                            a8Var.c(i7, zsb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(ue6.M0(2131750049, null), 2131231832, null);
                            a8Var.setOnClickListener(new zy4(py8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(a8Var, rxe.o(-1, -2));
                        }
                        ArrayList d = u1bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = u1bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    g05Var3 = g05Var4;
                                    if (f2b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        linearLayout = linearLayout2;
                                        z6 = z8;
                                        break;
                                    }
                                    g05Var4 = g05Var3;
                                    i10 = i11;
                                } else {
                                    g05Var3 = g05Var4;
                                    linearLayout = linearLayout2;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, py8Var3.c, py8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            py8 py8Var4 = py8Var3;
                            a8Var2.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i12 = zsb.E8;
                            a8Var2.c(i12, zsb.F8);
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
                            a8Var2.setOnClickListener(new n87(py8Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(a8Var2, rxe.o(-1, -2));
                            linearLayout2 = linearLayout;
                            py8Var3 = py8Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = i13;
                            i8 = i9;
                            g05Var4 = g05Var3;
                            z8 = true;
                            z7 = false;
                        }
                        py8Var = py8Var3;
                        savedStarGift = savedStarGift4;
                        g05Var = g05Var4;
                        L.b(2131232054, ue6.M0(2131750348, null), new m10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        py8Var = py8Var3;
                        savedStarGift = savedStarGift4;
                        g05Var = g05Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (ykaVar.c() && !py8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ue6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str = null;
                                M0 = ue6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            py8 py8Var5 = py8Var;
                            int i14 = i5;
                            py8Var2 = py8Var5;
                            savedStarGift2 = savedStarGift;
                            g05Var2 = g05Var;
                            z2 = true;
                            L.b(i14, M0, new au8(py8Var2, savedStarGift2, g05Var2, view, (byte) 5), false);
                            L.l(2131232800, ue6.M0(2131749983, str), new fy8(py8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            py8Var2 = py8Var;
                            savedStarGift2 = savedStarGift;
                            g05Var2 = g05Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (ykaVar.c() && py8Var2.d) {
                                L.b(2131232800, ue6.M0(2131749983, null), new fy8(py8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = fg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (tza.B1(i6, bh3.n(tL_starGiftUnique.owner_id))) {
                            if (tza.D1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749817;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749780;
                            }
                            L.b(i3, ue6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            py8 py8Var6 = py8Var2;
                                            oy8 oy8Var = new oy8(py8Var6, py8Var6.getContext(), py8Var6.b, py8Var6.a.c, py8Var6.c, (byte) 0);
                                            oy8Var.i2(savedStarGift6, null);
                                            oy8Var.v2(false);
                                            return;
                                        case 1:
                                            py8 py8Var7 = py8Var2;
                                            oy8 oy8Var2 = new oy8(py8Var7, py8Var7.getContext(), py8Var7.b, py8Var7.a.c, py8Var7.c, (byte) 1);
                                            oy8Var2.i2(savedStarGift6, null);
                                            oy8Var2.I1();
                                            return;
                                        default:
                                            py8 py8Var8 = py8Var2;
                                            oy8 oy8Var3 = new oy8(py8Var8, py8Var8.getContext(), py8Var8.b, py8Var8.a.c, py8Var8.c, (byte) 2);
                                            oy8Var3.i2(savedStarGift6, null);
                                            oy8Var3.V1();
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
                        L.l(2131232212, ue6.M0(2131751719, str), new fs8(py8Var2, str2, (byte) 22), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = ue6.M0(2131745179, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        py8 py8Var6 = py8Var2;
                                        oy8 oy8Var = new oy8(py8Var6, py8Var6.getContext(), py8Var6.b, py8Var6.a.c, py8Var6.c, (byte) 0);
                                        oy8Var.i2(savedStarGift6, null);
                                        oy8Var.v2(false);
                                        return;
                                    case 1:
                                        py8 py8Var7 = py8Var2;
                                        oy8 oy8Var2 = new oy8(py8Var7, py8Var7.getContext(), py8Var7.b, py8Var7.a.c, py8Var7.c, (byte) 1);
                                        oy8Var2.i2(savedStarGift6, null);
                                        oy8Var2.I1();
                                        return;
                                    default:
                                        py8 py8Var8 = py8Var2;
                                        oy8 oy8Var3 = new oy8(py8Var8, py8Var8.getContext(), py8Var8.b, py8Var8.a.c, py8Var8.c, (byte) 2);
                                        oy8Var3.i2(savedStarGift6, null);
                                        oy8Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        py8Var2 = py8Var;
                        savedStarGift2 = savedStarGift;
                        g05Var2 = g05Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (ykaVar.c() && py8Var2.d) {
                            L.b(2131232800, ue6.M0(2131749983, null), new fy8(py8Var2, (byte) 3), false);
                        }
                    }
                    if (tza.B1(i6, ykaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, ue6.M0(i2, str), new ma8(py8Var2, savedStarGift2, g05Var2, (byte) 16), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (bh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == yfc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, ue6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        py8 py8Var6 = py8Var2;
                                        oy8 oy8Var = new oy8(py8Var6, py8Var6.getContext(), py8Var6.b, py8Var6.a.c, py8Var6.c, (byte) 0);
                                        oy8Var.i2(savedStarGift6, null);
                                        oy8Var.v2(false);
                                        return;
                                    case 1:
                                        py8 py8Var7 = py8Var2;
                                        oy8 oy8Var2 = new oy8(py8Var7, py8Var7.getContext(), py8Var7.b, py8Var7.a.c, py8Var7.c, (byte) 1);
                                        oy8Var2.i2(savedStarGift6, null);
                                        oy8Var2.I1();
                                        return;
                                    default:
                                        py8 py8Var8 = py8Var2;
                                        oy8 oy8Var3 = new oy8(py8Var8, py8Var8.getContext(), py8Var8.b, py8Var8.a.c, py8Var8.c, (byte) 2);
                                        oy8Var3.i2(savedStarGift6, null);
                                        oy8Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (u1bVar.h() && py8Var2.d) {
                        L.b(2131232337, ue6.M0(2131749989, str), new ma8(py8Var2, savedStarGift2, L, (byte) 15), z2);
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
                        g05Var2.E.getImageReceiver().w0(z2);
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
        cdc cdcVar = (cdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        py8 py8Var = this.a;
        yka ykaVar = py8Var.a;
        int i = py8Var.b;
        if (py8Var.e != null) {
            Object obj3 = cdcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (py8Var.h) {
                    if (!py8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = py8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (py8Var.e.q(savedStarGift, z2, true)) {
                            p31.b0(ykaVar.a).Q(2131623982, 36, ue6.H(',', "GiftsPinLimit", fg7.s1(i).l4.S1.f())).j();
                        }
                        if (!z) {
                            py8Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                tza tzaVar = new tza(py8Var.getContext(), py8Var.b, ykaVar.c, py8Var.c, null);
                tzaVar.e3 = new fy8(py8Var, (byte) 2);
                tzaVar.I2 = new sc8(py8Var, savedStarGift, (byte) 15);
                tzaVar.i2(savedStarGift, py8Var.e);
                tzaVar.show();
            }
        }
    }
}
