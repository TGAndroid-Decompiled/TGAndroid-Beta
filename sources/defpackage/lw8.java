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
public final class lw8 implements pfc, qfc {
    public final qw8 a;

    public lw8(qw8 qw8Var) {
        this.a = qw8Var;
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        qw8 qw8Var;
        TL_stars.SavedStarGift savedStarGift;
        lz4 lz4Var;
        final qw8 qw8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        lz4 lz4Var2;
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
        lz4 lz4Var3;
        LinearLayout linearLayout;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        qw8 qw8Var3 = this.a;
        int i6 = qw8Var3.b;
        xia xiaVar = qw8Var3.a;
        boolean z7 = false;
        if (qw8Var3.e != null) {
            if (view instanceof lz4) {
                Object obj = ebcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    lz4 lz4Var4 = (lz4) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = xiaVar.a;
                    uza uzaVar = xiaVar.e;
                    bw5 J = bw5.J(eVar, view);
                    xiaVar.J = J;
                    if (uzaVar.h()) {
                        if (!qw8Var3.d) {
                            uzaVar.d().size();
                        }
                        bw5 K = J.K();
                        K.b(2131231244, nd6.M0(2131753717, null), new vo1(J, (byte) 2), false);
                        K.j();
                        ak3 ak3Var = new ak3(qw8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout2 = new LinearLayout(qw8Var3.getContext());
                        ak3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z8 = true;
                        K.q(ak3Var, dve.o(-1, -2));
                        if (uzaVar.d().size() + 1 < ye7.t1(i6).m4.z.f()) {
                            a8 a8Var = new a8(0, qw8Var3.c, qw8Var3.getContext(), false, false);
                            a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
                            int i7 = brb.E8;
                            a8Var.c(i7, brb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(nd6.M0(2131750025, null), 2131231830, null);
                            a8Var.setOnClickListener(new ey4(qw8Var3, J, savedStarGift4, (byte) 17));
                            linearLayout2.addView(a8Var, dve.o(-1, -2));
                        }
                        ArrayList d = uzaVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = uzaVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    lz4Var3 = lz4Var4;
                                    if (e0b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        linearLayout = linearLayout2;
                                        z6 = z8;
                                        break;
                                    }
                                    lz4Var4 = lz4Var3;
                                    i10 = i11;
                                } else {
                                    lz4Var3 = lz4Var4;
                                    linearLayout = linearLayout2;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, qw8Var3.c, qw8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            qw8 qw8Var4 = qw8Var3;
                            a8Var2.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
                            int i12 = brb.E8;
                            a8Var2.c(i12, brb.F8);
                            a8Var2.h(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                wm wmVar = new wm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new xd(wmVar, z8 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, wmVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, 2131232162, null);
                            }
                            ArrayList arrayList = d;
                            int i13 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            a8Var2.setOnClickListener(new f77(qw8Var4, z6, tL_starGiftCollection, savedStarGift5, J, (byte) 1));
                            linearLayout.addView(a8Var2, dve.o(-1, -2));
                            linearLayout2 = linearLayout;
                            qw8Var3 = qw8Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = i13;
                            i8 = i9;
                            lz4Var4 = lz4Var3;
                            z8 = true;
                            z7 = false;
                        }
                        qw8Var = qw8Var3;
                        savedStarGift = savedStarGift4;
                        lz4Var = lz4Var4;
                        J.b(2131232052, nd6.M0(2131750324, null), new b20(J, K, (byte) 7), false);
                        J.j();
                    } else {
                        qw8Var = qw8Var3;
                        savedStarGift = savedStarGift4;
                        lz4Var = lz4Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (xiaVar.c() && !qw8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = nd6.M0(2131749798, null);
                                i5 = 2131232419;
                            } else {
                                str = null;
                                M0 = nd6.M0(2131750004, null);
                                i5 = 2131232299;
                            }
                            qw8 qw8Var5 = qw8Var;
                            int i14 = i5;
                            qw8Var2 = qw8Var5;
                            savedStarGift2 = savedStarGift;
                            lz4Var2 = lz4Var;
                            z2 = true;
                            J.b(i14, M0, new as8(qw8Var2, savedStarGift2, lz4Var2, view, (byte) 4), false);
                            J.k(2131232798, nd6.M0(2131749959, str), new gw8(qw8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            qw8Var2 = qw8Var;
                            savedStarGift2 = savedStarGift;
                            lz4Var2 = lz4Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (xiaVar.c() && qw8Var2.d) {
                                J.b(2131232798, nd6.M0(2131749959, null), new gw8(qw8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ye7.t1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (sxa.H1(i6, fh3.n(tL_starGiftUnique.owner_id))) {
                            if (sxa.J1(i6, tL_starGiftUnique)) {
                                i3 = 2131231907;
                                i4 = 2131749793;
                            } else {
                                i3 = 2131231929;
                                i4 = 2131749756;
                            }
                            J.b(i3, nd6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            qw8 qw8Var6 = qw8Var2;
                                            pw8 pw8Var = new pw8(qw8Var6, qw8Var6.getContext(), qw8Var6.b, qw8Var6.a.c, qw8Var6.c, (byte) 0);
                                            pw8Var.o2(savedStarGift6, null);
                                            pw8Var.B2(false);
                                            return;
                                        case 1:
                                            qw8 qw8Var7 = qw8Var2;
                                            pw8 pw8Var2 = new pw8(qw8Var7, qw8Var7.getContext(), qw8Var7.b, qw8Var7.a.c, qw8Var7.c, (byte) 1);
                                            pw8Var2.o2(savedStarGift6, null);
                                            pw8Var2.O1();
                                            return;
                                        default:
                                            qw8 qw8Var8 = qw8Var2;
                                            pw8 pw8Var3 = new pw8(qw8Var8, qw8Var8.getContext(), qw8Var8.b, qw8Var8.a.c, qw8Var8.c, (byte) 2);
                                            pw8Var3.o2(savedStarGift6, null);
                                            pw8Var3.b2();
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
                        J.k(2131232210, nd6.M0(2131751695, str), new lr8(qw8Var2, str2, (byte) 19), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = nd6.M0(2131745155, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        J.k(2131232369, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        qw8 qw8Var6 = qw8Var2;
                                        pw8 pw8Var = new pw8(qw8Var6, qw8Var6.getContext(), qw8Var6.b, qw8Var6.a.c, qw8Var6.c, (byte) 0);
                                        pw8Var.o2(savedStarGift6, null);
                                        pw8Var.B2(false);
                                        return;
                                    case 1:
                                        qw8 qw8Var7 = qw8Var2;
                                        pw8 pw8Var2 = new pw8(qw8Var7, qw8Var7.getContext(), qw8Var7.b, qw8Var7.a.c, qw8Var7.c, (byte) 1);
                                        pw8Var2.o2(savedStarGift6, null);
                                        pw8Var2.O1();
                                        return;
                                    default:
                                        qw8 qw8Var8 = qw8Var2;
                                        pw8 pw8Var3 = new pw8(qw8Var8, qw8Var8.getContext(), qw8Var8.b, qw8Var8.a.c, qw8Var8.c, (byte) 2);
                                        pw8Var3.o2(savedStarGift6, null);
                                        pw8Var3.b2();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        qw8Var2 = qw8Var;
                        savedStarGift2 = savedStarGift;
                        lz4Var2 = lz4Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (xiaVar.c() && qw8Var2.d) {
                            J.b(2131232798, nd6.M0(2131749959, null), new gw8(qw8Var2, (byte) 3), false);
                        }
                    }
                    if (sxa.H1(i6, xiaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232230;
                            i2 = 2131749895;
                        } else {
                            i = 2131231837;
                            i2 = 2131750114;
                        }
                        z = false;
                        J.b(i, nd6.M0(i2, str), new bd8(qw8Var2, savedStarGift2, lz4Var2, (byte) 12), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (fh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == aec.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        J.k(2131231911, nd6.M0(2131749832, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        qw8 qw8Var6 = qw8Var2;
                                        pw8 pw8Var = new pw8(qw8Var6, qw8Var6.getContext(), qw8Var6.b, qw8Var6.a.c, qw8Var6.c, (byte) 0);
                                        pw8Var.o2(savedStarGift6, null);
                                        pw8Var.B2(false);
                                        return;
                                    case 1:
                                        qw8 qw8Var7 = qw8Var2;
                                        pw8 pw8Var2 = new pw8(qw8Var7, qw8Var7.getContext(), qw8Var7.b, qw8Var7.a.c, qw8Var7.c, (byte) 1);
                                        pw8Var2.o2(savedStarGift6, null);
                                        pw8Var2.O1();
                                        return;
                                    default:
                                        qw8 qw8Var8 = qw8Var2;
                                        pw8 pw8Var3 = new pw8(qw8Var8, qw8Var8.getContext(), qw8Var8.b, qw8Var8.a.c, qw8Var8.c, (byte) 2);
                                        pw8Var3.o2(savedStarGift6, null);
                                        pw8Var3.b2();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (uzaVar.h() && qw8Var2.d) {
                        J.b(2131232335, nd6.M0(2131749965, str), new bd8(qw8Var2, savedStarGift2, J, (byte) 11), z2);
                        J.F();
                        J.t();
                    }
                    if (J.y() > 0) {
                        J.W(5);
                        J.u = z2;
                        J.v = z2;
                        J.L = z2;
                        Point point = hm.q;
                        int min = Math.min(point.x, point.y);
                        J.N = min - hm.L(32.0f);
                        J.O = (int) (min * 0.6f);
                        J.V = z2;
                        J.c0 = z2;
                        J.a0();
                        lz4Var2.E.getImageReceiver().w0(z2);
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
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        qw8 qw8Var = this.a;
        xia xiaVar = qw8Var.a;
        int i = qw8Var.b;
        if (qw8Var.e != null) {
            Object obj3 = ebcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (qw8Var.h) {
                    if (!qw8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = qw8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (qw8Var.e.q(savedStarGift, z2, true)) {
                            d41.b0(xiaVar.a).Q(2131623982, 36, nd6.H(',', "GiftsPinLimit", ye7.t1(i).m4.R1.f())).j();
                        }
                        if (!z) {
                            qw8Var.f.x0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                sxa sxaVar = new sxa(qw8Var.getContext(), qw8Var.b, xiaVar.c, qw8Var.c, null);
                sxaVar.i3 = new gw8(qw8Var, (byte) 2);
                sxaVar.M2 = new va8(qw8Var, savedStarGift, (byte) 15);
                sxaVar.o2(savedStarGift, qw8Var.e);
                sxaVar.show();
            }
        }
    }
}
