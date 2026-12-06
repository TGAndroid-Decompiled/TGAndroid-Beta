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
public final class u09 implements kkc, lkc {
    public final b19 a;

    public u09(b19 b19Var) {
        this.a = b19Var;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        b19 b19Var;
        TL_stars.SavedStarGift savedStarGift;
        q15 q15Var;
        final b19 b19Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        q15 q15Var2;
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
        q15 q15Var3;
        LinearLayout linearLayout;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        b19 b19Var3 = this.a;
        int i6 = b19Var3.b;
        mna mnaVar = b19Var3.a;
        boolean z7 = false;
        if (b19Var3.e != null) {
            if (view instanceof q15) {
                Object obj = yfcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    q15 q15Var4 = (q15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = mnaVar.a;
                    n4b n4bVar = mnaVar.e;
                    sy5 L = sy5.L(eVar, view);
                    mnaVar.K = L;
                    if (n4bVar.h()) {
                        if (!b19Var3.d) {
                            n4bVar.d().size();
                        }
                        sy5 M = L.M();
                        M.b(2131231246, fg6.M0(2131753741, null), new uo1(L, (byte) 2), false);
                        M.k();
                        xk3 xk3Var = new xk3(b19Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout2 = new LinearLayout(b19Var3.getContext());
                        xk3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z8 = true;
                        M.r(xk3Var, n0f.o(-1, -2));
                        if (n4bVar.d().size() + 1 < qh7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, b19Var3.c, b19Var3.getContext(), false, false);
                            c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
                            int i7 = svb.E8;
                            c8Var.c(i7, svb.F8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(fg6.M0(2131750050, null), 2131231832, null);
                            c8Var.setOnClickListener(new j05(b19Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(c8Var, n0f.o(-1, -2));
                        }
                        ArrayList d = n4bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = n4bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    q15Var3 = q15Var4;
                                    if (x4b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        linearLayout = linearLayout2;
                                        z6 = z8;
                                        break;
                                    }
                                    q15Var4 = q15Var3;
                                    i10 = i11;
                                } else {
                                    q15Var3 = q15Var4;
                                    linearLayout = linearLayout2;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, b19Var3.c, b19Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            b19 b19Var4 = b19Var3;
                            c8Var2.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
                            int i12 = svb.E8;
                            c8Var2.c(i12, svb.F8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                jm jmVar = new jm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new jd(jmVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, jmVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, 2131232164, null);
                            }
                            ArrayList arrayList = d;
                            int i13 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new y97(b19Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(c8Var2, n0f.o(-1, -2));
                            linearLayout2 = linearLayout;
                            b19Var3 = b19Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = i13;
                            i8 = i9;
                            q15Var4 = q15Var3;
                            z8 = true;
                            z7 = false;
                        }
                        b19Var = b19Var3;
                        savedStarGift = savedStarGift4;
                        q15Var = q15Var4;
                        L.b(2131232054, fg6.M0(2131750349, null), new f20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        b19Var = b19Var3;
                        savedStarGift = savedStarGift4;
                        q15Var = q15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (mnaVar.c() && !b19Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = fg6.M0(2131749823, null);
                                i5 = 2131232421;
                            } else {
                                str = null;
                                M0 = fg6.M0(2131750029, null);
                                i5 = 2131232301;
                            }
                            b19 b19Var5 = b19Var;
                            int i14 = i5;
                            b19Var2 = b19Var5;
                            savedStarGift2 = savedStarGift;
                            q15Var2 = q15Var;
                            z2 = true;
                            L.b(i14, M0, new iw8(b19Var2, savedStarGift2, q15Var2, view, (byte) 5), false);
                            L.l(2131232805, fg6.M0(2131749984, str), new r09(b19Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            b19Var2 = b19Var;
                            savedStarGift2 = savedStarGift;
                            q15Var2 = q15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (mnaVar.c() && b19Var2.d) {
                                L.b(2131232805, fg6.M0(2131749984, null), new r09(b19Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = qh7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (m2b.B1(i6, ai3.n(tL_starGiftUnique.owner_id))) {
                            if (m2b.D1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749818;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749781;
                            }
                            L.b(i3, fg6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            b19 b19Var6 = b19Var2;
                                            a19 a19Var = new a19(b19Var6, b19Var6.getContext(), b19Var6.b, b19Var6.a.c, svb.b1(b19Var6.c), (byte) 0);
                                            a19Var.i2(savedStarGift6, null);
                                            a19Var.v2(false);
                                            return;
                                        case 1:
                                            b19 b19Var7 = b19Var2;
                                            a19 a19Var2 = new a19(b19Var7, b19Var7.getContext(), b19Var7.b, b19Var7.a.c, svb.b1(b19Var7.c), (byte) 1);
                                            a19Var2.i2(savedStarGift6, null);
                                            a19Var2.I1();
                                            return;
                                        default:
                                            b19 b19Var8 = b19Var2;
                                            a19 a19Var3 = new a19(b19Var8, b19Var8.getContext(), b19Var8.b, b19Var8.a.c, svb.b1(b19Var8.c), (byte) 2);
                                            a19Var3.i2(savedStarGift6, null);
                                            a19Var3.V1();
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
                        L.l(2131232212, fg6.M0(2131751720, str), new zy8(b19Var2, str2, (byte) 3), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = fg6.M0(2131745132, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        b19 b19Var6 = b19Var2;
                                        a19 a19Var = new a19(b19Var6, b19Var6.getContext(), b19Var6.b, b19Var6.a.c, svb.b1(b19Var6.c), (byte) 0);
                                        a19Var.i2(savedStarGift6, null);
                                        a19Var.v2(false);
                                        return;
                                    case 1:
                                        b19 b19Var7 = b19Var2;
                                        a19 a19Var2 = new a19(b19Var7, b19Var7.getContext(), b19Var7.b, b19Var7.a.c, svb.b1(b19Var7.c), (byte) 1);
                                        a19Var2.i2(savedStarGift6, null);
                                        a19Var2.I1();
                                        return;
                                    default:
                                        b19 b19Var8 = b19Var2;
                                        a19 a19Var3 = new a19(b19Var8, b19Var8.getContext(), b19Var8.b, b19Var8.a.c, svb.b1(b19Var8.c), (byte) 2);
                                        a19Var3.i2(savedStarGift6, null);
                                        a19Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        b19Var2 = b19Var;
                        savedStarGift2 = savedStarGift;
                        q15Var2 = q15Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (mnaVar.c() && b19Var2.d) {
                            L.b(2131232805, fg6.M0(2131749984, null), new r09(b19Var2, (byte) 3), false);
                        }
                    }
                    if (m2b.B1(i6, mnaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749920;
                        } else {
                            i = 2131231839;
                            i2 = 2131750139;
                        }
                        z = false;
                        L.b(i, fg6.M0(i2, str), new ic8(b19Var2, savedStarGift2, q15Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (ai3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == uic.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, fg6.M0(2131749857, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        b19 b19Var6 = b19Var2;
                                        a19 a19Var = new a19(b19Var6, b19Var6.getContext(), b19Var6.b, b19Var6.a.c, svb.b1(b19Var6.c), (byte) 0);
                                        a19Var.i2(savedStarGift6, null);
                                        a19Var.v2(false);
                                        return;
                                    case 1:
                                        b19 b19Var7 = b19Var2;
                                        a19 a19Var2 = new a19(b19Var7, b19Var7.getContext(), b19Var7.b, b19Var7.a.c, svb.b1(b19Var7.c), (byte) 1);
                                        a19Var2.i2(savedStarGift6, null);
                                        a19Var2.I1();
                                        return;
                                    default:
                                        b19 b19Var8 = b19Var2;
                                        a19 a19Var3 = new a19(b19Var8, b19Var8.getContext(), b19Var8.b, b19Var8.a.c, svb.b1(b19Var8.c), (byte) 2);
                                        a19Var3.i2(savedStarGift6, null);
                                        a19Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (n4bVar.h() && b19Var2.d) {
                        L.b(2131232337, fg6.M0(2131749990, str), new ic8(b19Var2, savedStarGift2, L, (byte) 18), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = ul.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - ul.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        q15Var2.E.getImageReceiver().w0(z2);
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
        yfc yfcVar = (yfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        b19 b19Var = this.a;
        mna mnaVar = b19Var.a;
        int i = b19Var.b;
        if (b19Var.e != null) {
            Object obj3 = yfcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (b19Var.h) {
                    if (!b19Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = b19Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (b19Var.e.r(savedStarGift, z2, true)) {
                            h41.b0(mnaVar.a).Q(2131623982, 36, fg6.H(',', "GiftsPinLimit", qh7.s1(i).n4.U1.f())).j();
                        }
                        if (!z) {
                            b19Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                m2b m2bVar = new m2b(b19Var.getContext(), b19Var.b, mnaVar.c, svb.b1(b19Var.c), null);
                m2bVar.e3 = new r09(b19Var, (byte) 2);
                m2bVar.I2 = new bf8(b19Var, savedStarGift, (byte) 14);
                m2bVar.i2(savedStarGift, b19Var.e);
                m2bVar.show();
            }
        }
    }
}
