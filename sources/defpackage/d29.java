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
public final class d29 implements elc, flc {
    public final k29 a;

    public d29(k29 k29Var) {
        this.a = k29Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sgc sgcVar = (sgc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        k29 k29Var = this.a;
        goa goaVar = k29Var.a;
        int i = k29Var.b;
        if (k29Var.e != null) {
            Object obj3 = sgcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (k29Var.h) {
                    if (!k29Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = k29Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (k29Var.e.r(savedStarGift, z2, true)) {
                            m41.b0(goaVar.a).Q(2131623982, 36, kh6.H(',', "GiftsPinLimit", xi7.s1(i).n4.U1.f())).j();
                        }
                        if (!z) {
                            k29Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                h3b h3bVar = new h3b(k29Var.getContext(), k29Var.b, goaVar.c, nwb.b1(k29Var.c), null);
                h3bVar.f3 = new a29(k29Var, (byte) 2);
                h3bVar.I2 = new gg8(k29Var, savedStarGift, (byte) 14);
                h3bVar.i2(savedStarGift, k29Var.e);
                h3bVar.show();
            }
        }
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        k29 k29Var;
        TL_stars.SavedStarGift savedStarGift;
        u25 u25Var;
        final k29 k29Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        u25 u25Var2;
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
        u25 u25Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        k29 k29Var3 = this.a;
        int i6 = k29Var3.b;
        goa goaVar = k29Var3.a;
        boolean z7 = false;
        if (k29Var3.e != null) {
            if (view instanceof u25) {
                Object obj = sgcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    u25 u25Var4 = (u25) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = goaVar.a;
                    i5b i5bVar = goaVar.e;
                    wz5 L = wz5.L(eVar, view);
                    goaVar.K = L;
                    if (i5bVar.h()) {
                        if (!k29Var3.d) {
                            i5bVar.d().size();
                        }
                        wz5 M = L.M();
                        M.b(2131231246, kh6.M0(2131753741, null), new zo1(L, (byte) 2), false);
                        M.k();
                        bl3 bl3Var = new bl3(k29Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(k29Var3.getContext());
                        bl3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(bl3Var, k1f.o(-1, -2));
                        if (i5bVar.d().size() + 1 < xi7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, k29Var3.c, k29Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i7 = nwb.E8;
                            c8Var.c(i7, nwb.F8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(kh6.M0(2131750050, null), 2131231833, null);
                            c8Var.setOnClickListener(new n15(k29Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(c8Var, k1f.o(-1, -2));
                        }
                        ArrayList d = i5bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r9 = i5bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r9.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r9.get(i10);
                                    int i11 = i10 + 1;
                                    u25Var3 = u25Var4;
                                    if (s5b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        z6 = z8;
                                        break;
                                    }
                                    u25Var4 = u25Var3;
                                    i10 = i11;
                                } else {
                                    u25Var3 = u25Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, k29Var3.c, k29Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            k29 k29Var4 = k29Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i12 = nwb.E8;
                            c8Var2.c(i12, nwb.F8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                qm qmVar = new qm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new id(qmVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, qmVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, 2131232166, null);
                            }
                            ArrayList arrayList = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z9 = z6;
                            LinearLayout linearLayout2 = linearLayout;
                            c8Var2.setOnClickListener(new db7(k29Var4, z9, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout2.addView(c8Var2, k1f.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            z8 = true;
                            z7 = false;
                            k29Var3 = k29Var4;
                            linearLayout = linearLayout2;
                            u25Var4 = u25Var3;
                        }
                        k29Var = k29Var3;
                        savedStarGift = savedStarGift4;
                        u25Var = u25Var4;
                        L.b(2131232056, kh6.M0(2131750349, null), new k20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        k29Var = k29Var3;
                        savedStarGift = savedStarGift4;
                        u25Var = u25Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (goaVar.c() && !k29Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = kh6.M0(2131749824, null);
                                i5 = 2131232423;
                            } else {
                                str3 = null;
                                M0 = kh6.M0(2131750029, null);
                                i5 = 2131232303;
                            }
                            int i13 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            k29Var2 = k29Var;
                            u25Var2 = u25Var;
                            z2 = true;
                            L.b(i13, M0, new nx8(k29Var2, savedStarGift2, u25Var2, view, (byte) 5), false);
                            L.l(2131232808, kh6.M0(2131749984, str), new a29(k29Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            k29Var2 = k29Var;
                            savedStarGift2 = savedStarGift;
                            u25Var2 = u25Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (goaVar.c() && k29Var2.d) {
                                L.b(2131232808, kh6.M0(2131749984, null), new a29(k29Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = xi7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (h3b.B1(i6, gi3.n(tL_starGiftUnique.owner_id))) {
                            if (h3b.D1(i6, tL_starGiftUnique)) {
                                i3 = 2131231910;
                                i4 = 2131749819;
                            } else {
                                i3 = 2131231932;
                                i4 = 2131749782;
                            }
                            L.b(i3, kh6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            k29 k29Var5 = k29Var2;
                                            j29 j29Var = new j29(k29Var5, k29Var5.getContext(), k29Var5.b, k29Var5.a.c, nwb.b1(k29Var5.c), (byte) 0);
                                            j29Var.i2(savedStarGift7, null);
                                            j29Var.w2(false);
                                            return;
                                        case 1:
                                            k29 k29Var6 = k29Var2;
                                            j29 j29Var2 = new j29(k29Var6, k29Var6.getContext(), k29Var6.b, k29Var6.a.c, nwb.b1(k29Var6.c), (byte) 1);
                                            j29Var2.i2(savedStarGift7, null);
                                            j29Var2.I1();
                                            return;
                                        default:
                                            k29 k29Var7 = k29Var2;
                                            j29 j29Var3 = new j29(k29Var7, k29Var7.getContext(), k29Var7.b, k29Var7.a.c, nwb.b1(k29Var7.c), (byte) 2);
                                            j29Var3.i2(savedStarGift7, null);
                                            j29Var3.V1();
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
                        L.l(2131232214, kh6.M0(2131751720, str), new rz8(k29Var2, str2, (byte) 6), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = kh6.M0(2131745123, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232373, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        k29 k29Var5 = k29Var2;
                                        j29 j29Var = new j29(k29Var5, k29Var5.getContext(), k29Var5.b, k29Var5.a.c, nwb.b1(k29Var5.c), (byte) 0);
                                        j29Var.i2(savedStarGift7, null);
                                        j29Var.w2(false);
                                        return;
                                    case 1:
                                        k29 k29Var6 = k29Var2;
                                        j29 j29Var2 = new j29(k29Var6, k29Var6.getContext(), k29Var6.b, k29Var6.a.c, nwb.b1(k29Var6.c), (byte) 1);
                                        j29Var2.i2(savedStarGift7, null);
                                        j29Var2.I1();
                                        return;
                                    default:
                                        k29 k29Var7 = k29Var2;
                                        j29 j29Var3 = new j29(k29Var7, k29Var7.getContext(), k29Var7.b, k29Var7.a.c, nwb.b1(k29Var7.c), (byte) 2);
                                        j29Var3.i2(savedStarGift7, null);
                                        j29Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        k29Var2 = k29Var;
                        savedStarGift2 = savedStarGift;
                        u25Var2 = u25Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (goaVar.c() && k29Var2.d) {
                            L.b(2131232808, kh6.M0(2131749984, null), new a29(k29Var2, (byte) 3), false);
                        }
                    }
                    if (h3b.B1(i6, goaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232234;
                            i2 = 2131749921;
                        } else {
                            i = 2131231840;
                            i2 = 2131750139;
                        }
                        z = false;
                        L.b(i, kh6.M0(i2, str), new wd8(k29Var2, savedStarGift2, u25Var2, (byte) 16), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (gi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == njc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231914, kh6.M0(2131749858, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        k29 k29Var5 = k29Var2;
                                        j29 j29Var = new j29(k29Var5, k29Var5.getContext(), k29Var5.b, k29Var5.a.c, nwb.b1(k29Var5.c), (byte) 0);
                                        j29Var.i2(savedStarGift7, null);
                                        j29Var.w2(false);
                                        return;
                                    case 1:
                                        k29 k29Var6 = k29Var2;
                                        j29 j29Var2 = new j29(k29Var6, k29Var6.getContext(), k29Var6.b, k29Var6.a.c, nwb.b1(k29Var6.c), (byte) 1);
                                        j29Var2.i2(savedStarGift7, null);
                                        j29Var2.I1();
                                        return;
                                    default:
                                        k29 k29Var7 = k29Var2;
                                        j29 j29Var3 = new j29(k29Var7, k29Var7.getContext(), k29Var7.b, k29Var7.a.c, nwb.b1(k29Var7.c), (byte) 2);
                                        j29Var3.i2(savedStarGift7, null);
                                        j29Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (i5bVar.h() && k29Var2.d) {
                        L.b(2131232339, kh6.M0(2131749990, str), new wd8(k29Var2, savedStarGift2, L, (byte) 17), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = bm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - bm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = z2;
                        L.o0 = z2;
                        L.c0();
                        u25Var2.E.getImageReceiver().w0(z2);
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
}
