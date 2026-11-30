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
public final class bw8 implements efc, ffc {
    public final gw8 a;

    public bw8(gw8 gw8Var) {
        this.a = gw8Var;
    }

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        gw8 gw8Var;
        TL_stars.SavedStarGift savedStarGift;
        py4 py4Var;
        final gw8 gw8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        py4 py4Var2;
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
        py4 py4Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        gw8 gw8Var3 = this.a;
        int i6 = gw8Var3.b;
        pia piaVar = gw8Var3.a;
        boolean z7 = false;
        if (gw8Var3.e != null) {
            if (view instanceof py4) {
                Object obj = tacVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    py4 py4Var4 = (py4) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = piaVar.a;
                    mza mzaVar = piaVar.e;
                    gv5 L = gv5.L(eVar, view);
                    piaVar.J = L;
                    if (mzaVar.h()) {
                        if (!gw8Var3.d) {
                            mzaVar.d().size();
                        }
                        gv5 M = L.M();
                        M.b(2131231246, sc6.M0(2131753741, null), new xn1(L, (byte) 2), false);
                        M.k();
                        cj3 cj3Var = new cj3(gw8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout = new LinearLayout(gw8Var3.getContext());
                        cj3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(cj3Var, que.o(-1, -2));
                        if (mzaVar.d().size() + 1 < ce7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, gw8Var3.c, gw8Var3.getContext(), false, false);
                            a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i7 = pqb.E8;
                            a8Var.c(i7, pqb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(sc6.M0(2131750049, null), 2131231832, null);
                            a8Var.setOnClickListener(new ix4(gw8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, que.o(-1, -2));
                        }
                        ArrayList d = mzaVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r9 = mzaVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r9.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r9.get(i10);
                                    int i11 = i10 + 1;
                                    py4Var3 = py4Var4;
                                    if (wza.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        z6 = z8;
                                        break;
                                    }
                                    py4Var4 = py4Var3;
                                    i10 = i11;
                                } else {
                                    py4Var3 = py4Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, gw8Var3.c, gw8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            gw8 gw8Var4 = gw8Var3;
                            a8Var2.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                            int i12 = pqb.E8;
                            a8Var2.c(i12, pqb.F8);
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
                            a8Var2.setOnClickListener(new l67(gw8Var4, z9, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout2.addView(a8Var2, que.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            z8 = true;
                            z7 = false;
                            gw8Var3 = gw8Var4;
                            linearLayout = linearLayout2;
                            py4Var4 = py4Var3;
                        }
                        gw8Var = gw8Var3;
                        savedStarGift = savedStarGift4;
                        py4Var = py4Var4;
                        L.b(2131232054, sc6.M0(2131750348, null), new b10(L, M, (byte) 8), false);
                        L.k();
                    } else {
                        gw8Var = gw8Var3;
                        savedStarGift = savedStarGift4;
                        py4Var = py4Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (piaVar.c() && !gw8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = sc6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str3 = null;
                                M0 = sc6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            int i13 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            gw8Var2 = gw8Var;
                            py4Var2 = py4Var;
                            z2 = true;
                            L.b(i13, M0, new rr8(gw8Var2, savedStarGift2, py4Var2, view, (byte) 5), false);
                            L.l(2131232800, sc6.M0(2131749983, str), new wv8(gw8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            gw8Var2 = gw8Var;
                            savedStarGift2 = savedStarGift;
                            py4Var2 = py4Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (piaVar.c() && gw8Var2.d) {
                                L.b(2131232800, sc6.M0(2131749983, null), new wv8(gw8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ce7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (kxa.H1(i6, fg3.n(tL_starGiftUnique.owner_id))) {
                            if (kxa.J1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749817;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749780;
                            }
                            L.b(i3, sc6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            gw8 gw8Var5 = gw8Var2;
                                            fw8 fw8Var = new fw8(gw8Var5, gw8Var5.getContext(), gw8Var5.b, gw8Var5.a.c, gw8Var5.c, (byte) 0);
                                            fw8Var.o2(savedStarGift7, null);
                                            fw8Var.B2(false);
                                            return;
                                        case 1:
                                            gw8 gw8Var6 = gw8Var2;
                                            fw8 fw8Var2 = new fw8(gw8Var6, gw8Var6.getContext(), gw8Var6.b, gw8Var6.a.c, gw8Var6.c, (byte) 1);
                                            fw8Var2.o2(savedStarGift7, null);
                                            fw8Var2.O1();
                                            return;
                                        default:
                                            gw8 gw8Var7 = gw8Var2;
                                            fw8 fw8Var3 = new fw8(gw8Var7, gw8Var7.getContext(), gw8Var7.b, gw8Var7.a.c, gw8Var7.c, (byte) 2);
                                            fw8Var3.o2(savedStarGift7, null);
                                            fw8Var3.b2();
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
                        L.l(2131232212, sc6.M0(2131751719, str), new wp8(gw8Var2, str2, (byte) 21), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = sc6.M0(2131745179, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        gw8 gw8Var5 = gw8Var2;
                                        fw8 fw8Var = new fw8(gw8Var5, gw8Var5.getContext(), gw8Var5.b, gw8Var5.a.c, gw8Var5.c, (byte) 0);
                                        fw8Var.o2(savedStarGift7, null);
                                        fw8Var.B2(false);
                                        return;
                                    case 1:
                                        gw8 gw8Var6 = gw8Var2;
                                        fw8 fw8Var2 = new fw8(gw8Var6, gw8Var6.getContext(), gw8Var6.b, gw8Var6.a.c, gw8Var6.c, (byte) 1);
                                        fw8Var2.o2(savedStarGift7, null);
                                        fw8Var2.O1();
                                        return;
                                    default:
                                        gw8 gw8Var7 = gw8Var2;
                                        fw8 fw8Var3 = new fw8(gw8Var7, gw8Var7.getContext(), gw8Var7.b, gw8Var7.a.c, gw8Var7.c, (byte) 2);
                                        fw8Var3.o2(savedStarGift7, null);
                                        fw8Var3.b2();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        gw8Var2 = gw8Var;
                        savedStarGift2 = savedStarGift;
                        py4Var2 = py4Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (piaVar.c() && gw8Var2.d) {
                            L.b(2131232800, sc6.M0(2131749983, null), new wv8(gw8Var2, (byte) 3), false);
                        }
                    }
                    if (kxa.H1(i6, piaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, sc6.M0(i2, str), new a88(gw8Var2, savedStarGift2, py4Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (fg3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == pdc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, sc6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        gw8 gw8Var5 = gw8Var2;
                                        fw8 fw8Var = new fw8(gw8Var5, gw8Var5.getContext(), gw8Var5.b, gw8Var5.a.c, gw8Var5.c, (byte) 0);
                                        fw8Var.o2(savedStarGift7, null);
                                        fw8Var.B2(false);
                                        return;
                                    case 1:
                                        gw8 gw8Var6 = gw8Var2;
                                        fw8 fw8Var2 = new fw8(gw8Var6, gw8Var6.getContext(), gw8Var6.b, gw8Var6.a.c, gw8Var6.c, (byte) 1);
                                        fw8Var2.o2(savedStarGift7, null);
                                        fw8Var2.O1();
                                        return;
                                    default:
                                        gw8 gw8Var7 = gw8Var2;
                                        fw8 fw8Var3 = new fw8(gw8Var7, gw8Var7.getContext(), gw8Var7.b, gw8Var7.a.c, gw8Var7.c, (byte) 2);
                                        fw8Var3.o2(savedStarGift7, null);
                                        fw8Var3.b2();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (mzaVar.h() && gw8Var2.d) {
                        L.b(2131232337, sc6.M0(2131749989, str), new a88(gw8Var2, savedStarGift2, L, (byte) 16), z2);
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
                        py4Var2.E.getImageReceiver().w0(z2);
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
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        gw8 gw8Var = this.a;
        pia piaVar = gw8Var.a;
        int i = gw8Var.b;
        if (gw8Var.e != null) {
            Object obj3 = tacVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (gw8Var.h) {
                    if (!gw8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = gw8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (gw8Var.e.q(savedStarGift, z2, true)) {
                            e31.b0(piaVar.a).Q(2131623982, 36, sc6.H(',', "GiftsPinLimit", ce7.s1(i).l4.R1.f())).j();
                        }
                        if (!z) {
                            gw8Var.f.y0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                kxa kxaVar = new kxa(gw8Var.getContext(), gw8Var.b, piaVar.c, gw8Var.c, null);
                kxaVar.i3 = new wv8(gw8Var, (byte) 2);
                kxaVar.M2 = new ka8(gw8Var, savedStarGift, (byte) 15);
                kxaVar.o2(savedStarGift, gw8Var.e);
                kxaVar.show();
            }
        }
    }
}
