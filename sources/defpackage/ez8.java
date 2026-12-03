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
public final class ez8 implements nic, oic {
    public final jz8 a;

    public ez8(jz8 jz8Var) {
        this.a = jz8Var;
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        jz8 jz8Var;
        TL_stars.SavedStarGift savedStarGift;
        a15 a15Var;
        final jz8 jz8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        a15 a15Var2;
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
        a15 a15Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        jz8 jz8Var3 = this.a;
        int i6 = jz8Var3.b;
        qla qlaVar = jz8Var3.a;
        boolean z7 = false;
        if (jz8Var3.e != null) {
            if (view instanceof a15) {
                Object obj = becVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    a15 a15Var4 = (a15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = qlaVar.a;
                    r2b r2bVar = qlaVar.e;
                    by5 L = by5.L(eVar, view);
                    qlaVar.J = L;
                    if (r2bVar.h()) {
                        if (!jz8Var3.d) {
                            r2bVar.d().size();
                        }
                        by5 M = L.M();
                        M.b(2131231246, of6.M0(2131753741, null), new wo1(L, (byte) 2), false);
                        M.k();
                        rk3 rk3Var = new rk3(jz8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout = new LinearLayout(jz8Var3.getContext());
                        rk3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(rk3Var, sye.o(-1, -2));
                        if (r2bVar.d().size() + 1 < yg7.s1(i6).l4.A.f()) {
                            a8 a8Var = new a8(0, jz8Var3.c, jz8Var3.getContext(), false, false);
                            a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                            int i7 = wtb.E8;
                            a8Var.c(i7, wtb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(of6.M0(2131750049, null), 2131231832, null);
                            a8Var.setOnClickListener(new tz4(jz8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, sye.o(-1, -2));
                        }
                        ArrayList d = r2bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r9 = r2bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r9.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r9.get(i10);
                                    int i11 = i10 + 1;
                                    a15Var3 = a15Var4;
                                    if (b3b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        z6 = z8;
                                        break;
                                    }
                                    a15Var4 = a15Var3;
                                    i10 = i11;
                                } else {
                                    a15Var3 = a15Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, jz8Var3.c, jz8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            jz8 jz8Var4 = jz8Var3;
                            a8Var2.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                            int i12 = wtb.E8;
                            a8Var2.c(i12, wtb.F8);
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
                            a8Var2.setOnClickListener(new g97(jz8Var4, z9, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout2.addView(a8Var2, sye.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            z8 = true;
                            z7 = false;
                            jz8Var3 = jz8Var4;
                            linearLayout = linearLayout2;
                            a15Var4 = a15Var3;
                        }
                        jz8Var = jz8Var3;
                        savedStarGift = savedStarGift4;
                        a15Var = a15Var4;
                        L.b(2131232054, of6.M0(2131750348, null), new z10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        jz8Var = jz8Var3;
                        savedStarGift = savedStarGift4;
                        a15Var = a15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (qlaVar.c() && !jz8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = of6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str3 = null;
                                M0 = of6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            int i13 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            jz8Var2 = jz8Var;
                            a15Var2 = a15Var;
                            z2 = true;
                            L.b(i13, M0, new uu8(jz8Var2, savedStarGift2, a15Var2, view, (byte) 5), false);
                            L.l(2131232801, of6.M0(2131749983, str), new zy8(jz8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            jz8Var2 = jz8Var;
                            savedStarGift2 = savedStarGift;
                            a15Var2 = a15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (qlaVar.c() && jz8Var2.d) {
                                L.b(2131232801, of6.M0(2131749983, null), new zy8(jz8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = yg7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (p0b.B1(i6, uh3.n(tL_starGiftUnique.owner_id))) {
                            if (p0b.D1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749817;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749780;
                            }
                            L.b(i3, of6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            jz8 jz8Var5 = jz8Var2;
                                            iz8 iz8Var = new iz8(jz8Var5, jz8Var5.getContext(), jz8Var5.b, jz8Var5.a.c, jz8Var5.c, (byte) 0);
                                            iz8Var.i2(savedStarGift7, null);
                                            iz8Var.v2(false);
                                            return;
                                        case 1:
                                            jz8 jz8Var6 = jz8Var2;
                                            iz8 iz8Var2 = new iz8(jz8Var6, jz8Var6.getContext(), jz8Var6.b, jz8Var6.a.c, jz8Var6.c, (byte) 1);
                                            iz8Var2.i2(savedStarGift7, null);
                                            iz8Var2.I1();
                                            return;
                                        default:
                                            jz8 jz8Var7 = jz8Var2;
                                            iz8 iz8Var3 = new iz8(jz8Var7, jz8Var7.getContext(), jz8Var7.b, jz8Var7.a.c, jz8Var7.c, (byte) 2);
                                            iz8Var3.i2(savedStarGift7, null);
                                            iz8Var3.V1();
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
                        L.l(2131232212, of6.M0(2131751719, str), new ms8(jz8Var2, str2, (byte) 23), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = of6.M0(2131745174, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        jz8 jz8Var5 = jz8Var2;
                                        iz8 iz8Var = new iz8(jz8Var5, jz8Var5.getContext(), jz8Var5.b, jz8Var5.a.c, jz8Var5.c, (byte) 0);
                                        iz8Var.i2(savedStarGift7, null);
                                        iz8Var.v2(false);
                                        return;
                                    case 1:
                                        jz8 jz8Var6 = jz8Var2;
                                        iz8 iz8Var2 = new iz8(jz8Var6, jz8Var6.getContext(), jz8Var6.b, jz8Var6.a.c, jz8Var6.c, (byte) 1);
                                        iz8Var2.i2(savedStarGift7, null);
                                        iz8Var2.I1();
                                        return;
                                    default:
                                        jz8 jz8Var7 = jz8Var2;
                                        iz8 iz8Var3 = new iz8(jz8Var7, jz8Var7.getContext(), jz8Var7.b, jz8Var7.a.c, jz8Var7.c, (byte) 2);
                                        iz8Var3.i2(savedStarGift7, null);
                                        iz8Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        jz8Var2 = jz8Var;
                        savedStarGift2 = savedStarGift;
                        a15Var2 = a15Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (qlaVar.c() && jz8Var2.d) {
                            L.b(2131232801, of6.M0(2131749983, null), new zy8(jz8Var2, (byte) 3), false);
                        }
                    }
                    if (p0b.B1(i6, qlaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, of6.M0(i2, str), new ab8(jz8Var2, savedStarGift2, a15Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (uh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == xgc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, of6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        jz8 jz8Var5 = jz8Var2;
                                        iz8 iz8Var = new iz8(jz8Var5, jz8Var5.getContext(), jz8Var5.b, jz8Var5.a.c, jz8Var5.c, (byte) 0);
                                        iz8Var.i2(savedStarGift7, null);
                                        iz8Var.v2(false);
                                        return;
                                    case 1:
                                        jz8 jz8Var6 = jz8Var2;
                                        iz8 iz8Var2 = new iz8(jz8Var6, jz8Var6.getContext(), jz8Var6.b, jz8Var6.a.c, jz8Var6.c, (byte) 1);
                                        iz8Var2.i2(savedStarGift7, null);
                                        iz8Var2.I1();
                                        return;
                                    default:
                                        jz8 jz8Var7 = jz8Var2;
                                        iz8 iz8Var3 = new iz8(jz8Var7, jz8Var7.getContext(), jz8Var7.b, jz8Var7.a.c, jz8Var7.c, (byte) 2);
                                        iz8Var3.i2(savedStarGift7, null);
                                        iz8Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (r2bVar.h() && jz8Var2.d) {
                        L.b(2131232337, of6.M0(2131749989, str), new ab8(jz8Var2, savedStarGift2, L, (byte) 16), z2);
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
                        a15Var2.E.getImageReceiver().w0(z2);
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
        bec becVar = (bec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        jz8 jz8Var = this.a;
        qla qlaVar = jz8Var.a;
        int i = jz8Var.b;
        if (jz8Var.e != null) {
            Object obj3 = becVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (jz8Var.h) {
                    if (!jz8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = jz8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (jz8Var.e.q(savedStarGift, z2, true)) {
                            b41.b0(qlaVar.a).Q(2131623982, 36, of6.H(',', "GiftsPinLimit", yg7.s1(i).l4.T1.f())).j();
                        }
                        if (!z) {
                            jz8Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                p0b p0bVar = new p0b(jz8Var.getContext(), jz8Var.b, qlaVar.c, jz8Var.c, null);
                p0bVar.e3 = new zy8(jz8Var, (byte) 2);
                p0bVar.I2 = new ld8(jz8Var, savedStarGift, (byte) 15);
                p0bVar.i2(savedStarGift, jz8Var.e);
                p0bVar.show();
            }
        }
    }
}
