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
public final class oy8 implements thc, uhc {
    public final ty8 a;

    public oy8(ty8 ty8Var) {
        this.a = ty8Var;
    }

    @Override
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        ty8 ty8Var;
        TL_stars.SavedStarGift savedStarGift;
        g05 g05Var;
        final ty8 ty8Var2;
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
        String str3;
        String M0;
        int i5;
        g05 g05Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        ty8 ty8Var3 = this.a;
        int i6 = ty8Var3.b;
        cla claVar = ty8Var3.a;
        boolean z7 = false;
        if (ty8Var3.e != null) {
            if (view instanceof g05) {
                Object obj = hdcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    g05 g05Var4 = (g05) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = claVar.a;
                    z1b z1bVar = claVar.e;
                    hx5 L = hx5.L(eVar, view);
                    claVar.J = L;
                    if (z1bVar.h()) {
                        if (!ty8Var3.d) {
                            z1bVar.d().size();
                        }
                        hx5 M = L.M();
                        M.b(2131231246, ue6.M0(2131753741, null), new jo1(L, (byte) 2), false);
                        M.k();
                        yj3 yj3Var = new yj3(ty8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout = new LinearLayout(ty8Var3.getContext());
                        yj3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(yj3Var, vxe.o(-1, -2));
                        if (z1bVar.d().size() + 1 < fg7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, ty8Var3.c, ty8Var3.getContext(), false, false);
                            a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i7 = etb.E8;
                            a8Var.c(i7, etb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(ue6.M0(2131750049, null), 2131231832, null);
                            a8Var.setOnClickListener(new zy4(ty8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, vxe.o(-1, -2));
                        }
                        ArrayList d = z1bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r9 = z1bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r9.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r9.get(i10);
                                    int i11 = i10 + 1;
                                    g05Var3 = g05Var4;
                                    if (j2b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        z6 = z8;
                                        break;
                                    }
                                    g05Var4 = g05Var3;
                                    i10 = i11;
                                } else {
                                    g05Var3 = g05Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, ty8Var3.c, ty8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            ty8 ty8Var4 = ty8Var3;
                            a8Var2.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i12 = etb.E8;
                            a8Var2.c(i12, etb.F8);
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
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z9 = z6;
                            LinearLayout linearLayout2 = linearLayout;
                            a8Var2.setOnClickListener(new n87(ty8Var4, z9, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout2.addView(a8Var2, vxe.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            z8 = true;
                            z7 = false;
                            ty8Var3 = ty8Var4;
                            linearLayout = linearLayout2;
                            g05Var4 = g05Var3;
                        }
                        ty8Var = ty8Var3;
                        savedStarGift = savedStarGift4;
                        g05Var = g05Var4;
                        L.b(2131232054, ue6.M0(2131750348, null), new m10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        ty8Var = ty8Var3;
                        savedStarGift = savedStarGift4;
                        g05Var = g05Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (claVar.c() && !ty8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = ue6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str3 = null;
                                M0 = ue6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            int i13 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            ty8Var2 = ty8Var;
                            g05Var2 = g05Var;
                            z2 = true;
                            L.b(i13, M0, new eu8(ty8Var2, savedStarGift2, g05Var2, view, (byte) 5), false);
                            L.l(2131232801, ue6.M0(2131749983, str), new jy8(ty8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            ty8Var2 = ty8Var;
                            savedStarGift2 = savedStarGift;
                            g05Var2 = g05Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (claVar.c() && ty8Var2.d) {
                                L.b(2131232801, ue6.M0(2131749983, null), new jy8(ty8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = fg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (xza.B1(i6, bh3.n(tL_starGiftUnique.owner_id))) {
                            if (xza.D1(i6, tL_starGiftUnique)) {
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
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            ty8 ty8Var5 = ty8Var2;
                                            sy8 sy8Var = new sy8(ty8Var5, ty8Var5.getContext(), ty8Var5.b, ty8Var5.a.c, ty8Var5.c, (byte) 0);
                                            sy8Var.i2(savedStarGift7, null);
                                            sy8Var.v2(false);
                                            return;
                                        case 1:
                                            ty8 ty8Var6 = ty8Var2;
                                            sy8 sy8Var2 = new sy8(ty8Var6, ty8Var6.getContext(), ty8Var6.b, ty8Var6.a.c, ty8Var6.c, (byte) 1);
                                            sy8Var2.i2(savedStarGift7, null);
                                            sy8Var2.I1();
                                            return;
                                        default:
                                            ty8 ty8Var7 = ty8Var2;
                                            sy8 sy8Var3 = new sy8(ty8Var7, ty8Var7.getContext(), ty8Var7.b, ty8Var7.a.c, ty8Var7.c, (byte) 2);
                                            sy8Var3.i2(savedStarGift7, null);
                                            sy8Var3.V1();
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
                        L.l(2131232212, ue6.M0(2131751719, str), new yr8(ty8Var2, str2, (byte) 23), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = ue6.M0(2131745174, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        ty8 ty8Var5 = ty8Var2;
                                        sy8 sy8Var = new sy8(ty8Var5, ty8Var5.getContext(), ty8Var5.b, ty8Var5.a.c, ty8Var5.c, (byte) 0);
                                        sy8Var.i2(savedStarGift7, null);
                                        sy8Var.v2(false);
                                        return;
                                    case 1:
                                        ty8 ty8Var6 = ty8Var2;
                                        sy8 sy8Var2 = new sy8(ty8Var6, ty8Var6.getContext(), ty8Var6.b, ty8Var6.a.c, ty8Var6.c, (byte) 1);
                                        sy8Var2.i2(savedStarGift7, null);
                                        sy8Var2.I1();
                                        return;
                                    default:
                                        ty8 ty8Var7 = ty8Var2;
                                        sy8 sy8Var3 = new sy8(ty8Var7, ty8Var7.getContext(), ty8Var7.b, ty8Var7.a.c, ty8Var7.c, (byte) 2);
                                        sy8Var3.i2(savedStarGift7, null);
                                        sy8Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        ty8Var2 = ty8Var;
                        savedStarGift2 = savedStarGift;
                        g05Var2 = g05Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (claVar.c() && ty8Var2.d) {
                            L.b(2131232801, ue6.M0(2131749983, null), new jy8(ty8Var2, (byte) 3), false);
                        }
                    }
                    if (xza.B1(i6, claVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, ue6.M0(i2, str), new la8(ty8Var2, savedStarGift2, g05Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (bh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == dgc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, ue6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        ty8 ty8Var5 = ty8Var2;
                                        sy8 sy8Var = new sy8(ty8Var5, ty8Var5.getContext(), ty8Var5.b, ty8Var5.a.c, ty8Var5.c, (byte) 0);
                                        sy8Var.i2(savedStarGift7, null);
                                        sy8Var.v2(false);
                                        return;
                                    case 1:
                                        ty8 ty8Var6 = ty8Var2;
                                        sy8 sy8Var2 = new sy8(ty8Var6, ty8Var6.getContext(), ty8Var6.b, ty8Var6.a.c, ty8Var6.c, (byte) 1);
                                        sy8Var2.i2(savedStarGift7, null);
                                        sy8Var2.I1();
                                        return;
                                    default:
                                        ty8 ty8Var7 = ty8Var2;
                                        sy8 sy8Var3 = new sy8(ty8Var7, ty8Var7.getContext(), ty8Var7.b, ty8Var7.a.c, ty8Var7.c, (byte) 2);
                                        sy8Var3.i2(savedStarGift7, null);
                                        sy8Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (z1bVar.h() && ty8Var2.d) {
                        L.b(2131232337, ue6.M0(2131749989, str), new la8(ty8Var2, savedStarGift2, L, (byte) 16), z2);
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
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hdc hdcVar = (hdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ty8 ty8Var = this.a;
        cla claVar = ty8Var.a;
        int i = ty8Var.b;
        if (ty8Var.e != null) {
            Object obj3 = hdcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (ty8Var.h) {
                    if (!ty8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = ty8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (ty8Var.e.q(savedStarGift, z2, true)) {
                            p31.b0(claVar.a).Q(2131623982, 36, ue6.H(',', "GiftsPinLimit", fg7.s1(i).l4.S1.f())).j();
                        }
                        if (!z) {
                            ty8Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                xza xzaVar = new xza(ty8Var.getContext(), ty8Var.b, claVar.c, ty8Var.c, null);
                xzaVar.e3 = new jy8(ty8Var, (byte) 2);
                xzaVar.I2 = new wc8(ty8Var, savedStarGift, (byte) 15);
                xzaVar.i2(savedStarGift, ty8Var.e);
                xzaVar.show();
            }
        }
    }
}
