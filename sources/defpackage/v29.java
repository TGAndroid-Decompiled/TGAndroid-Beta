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
public final class v29 implements omc, pmc {
    public final c39 a;

    public v29(c39 c39Var) {
        this.a = c39Var;
    }

    @Override
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        c39 c39Var;
        TL_stars.SavedStarGift savedStarGift;
        h35 h35Var;
        final c39 c39Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        h35 h35Var2;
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
        h35 h35Var3;
        LinearLayout linearLayout;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        c39 c39Var3 = this.a;
        int i6 = c39Var3.b;
        ipa ipaVar = c39Var3.a;
        boolean z7 = false;
        if (c39Var3.e != null) {
            if (view instanceof h35) {
                Object obj = zhcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    h35 h35Var4 = (h35) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = ipaVar.a;
                    q6b q6bVar = ipaVar.e;
                    q06 L = q06.L(eVar, view);
                    ipaVar.K = L;
                    if (q6bVar.h()) {
                        if (!c39Var3.d) {
                            q6bVar.d().size();
                        }
                        q06 M = L.M();
                        M.b(2131231246, fi6.M0(2131753742, null), new uo1(L, (byte) 2), false);
                        M.k();
                        nl3 nl3Var = new nl3(c39Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout2 = new LinearLayout(c39Var3.getContext());
                        nl3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z8 = true;
                        M.r(nl3Var, x2f.o(-1, -2));
                        if (q6bVar.d().size() + 1 < ij7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, c39Var3.c, c39Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i7 = vxb.y8;
                            c8Var.c(i7, vxb.z8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(fi6.M0(2131750047, null), 2131231833, null);
                            c8Var.setOnClickListener(new rx4(c39Var3, L, savedStarGift4, (byte) 18));
                            linearLayout2.addView(c8Var, x2f.o(-1, -2));
                        }
                        ArrayList d = q6bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = q6bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    h35Var3 = h35Var4;
                                    if (a7b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        linearLayout = linearLayout2;
                                        z6 = z8;
                                        break;
                                    }
                                    h35Var4 = h35Var3;
                                    i10 = i11;
                                } else {
                                    h35Var3 = h35Var4;
                                    linearLayout = linearLayout2;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, c39Var3.c, c39Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            c39 c39Var4 = c39Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i12 = vxb.y8;
                            c8Var2.c(i12, vxb.z8);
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
                            int i13 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new kb7(c39Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(c8Var2, x2f.o(-1, -2));
                            linearLayout2 = linearLayout;
                            c39Var3 = c39Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = i13;
                            i8 = i9;
                            h35Var4 = h35Var3;
                            z8 = true;
                            z7 = false;
                        }
                        c39Var = c39Var3;
                        savedStarGift = savedStarGift4;
                        h35Var = h35Var4;
                        L.b(2131232056, fi6.M0(2131750346, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        c39Var = c39Var3;
                        savedStarGift = savedStarGift4;
                        h35Var = h35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (ipaVar.c() && !c39Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = fi6.M0(2131749821, null);
                                i5 = 2131232423;
                            } else {
                                str = null;
                                M0 = fi6.M0(2131750026, null);
                                i5 = 2131232303;
                            }
                            c39 c39Var5 = c39Var;
                            int i14 = i5;
                            c39Var2 = c39Var5;
                            savedStarGift2 = savedStarGift;
                            h35Var2 = h35Var;
                            z2 = true;
                            L.b(i14, M0, new cy8(c39Var2, savedStarGift2, h35Var2, view, (byte) 6), false);
                            L.l(2131232808, fi6.M0(2131749981, str), new s29(c39Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            c39Var2 = c39Var;
                            savedStarGift2 = savedStarGift;
                            h35Var2 = h35Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (ipaVar.c() && c39Var2.d) {
                                L.b(2131232808, fi6.M0(2131749981, null), new s29(c39Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ij7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (p4b.D1(i6, ri3.n(tL_starGiftUnique.owner_id))) {
                            if (p4b.F1(i6, tL_starGiftUnique)) {
                                i3 = 2131231910;
                                i4 = 2131749816;
                            } else {
                                i3 = 2131231932;
                                i4 = 2131749779;
                            }
                            L.b(i3, fi6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            c39 c39Var6 = c39Var2;
                                            b39 b39Var = new b39(c39Var6, c39Var6.getContext(), c39Var6.b, c39Var6.a.c, vxb.a1(c39Var6.c), (byte) 0);
                                            b39Var.j2(savedStarGift6, null);
                                            b39Var.x2(false);
                                            return;
                                        case 1:
                                            c39 c39Var7 = c39Var2;
                                            b39 b39Var2 = new b39(c39Var7, c39Var7.getContext(), c39Var7.b, c39Var7.a.c, vxb.a1(c39Var7.c), (byte) 1);
                                            b39Var2.j2(savedStarGift6, null);
                                            b39Var2.K1();
                                            return;
                                        default:
                                            c39 c39Var8 = c39Var2;
                                            b39 b39Var3 = new b39(c39Var8, c39Var8.getContext(), c39Var8.b, c39Var8.a.c, vxb.a1(c39Var8.c), (byte) 2);
                                            b39Var3.j2(savedStarGift6, null);
                                            b39Var3.X1();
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
                        L.l(2131232214, fi6.M0(2131751721, str), new j09(c39Var2, str2, (byte) 6), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = fi6.M0(2131745093, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232373, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        c39 c39Var6 = c39Var2;
                                        b39 b39Var = new b39(c39Var6, c39Var6.getContext(), c39Var6.b, c39Var6.a.c, vxb.a1(c39Var6.c), (byte) 0);
                                        b39Var.j2(savedStarGift6, null);
                                        b39Var.x2(false);
                                        return;
                                    case 1:
                                        c39 c39Var7 = c39Var2;
                                        b39 b39Var2 = new b39(c39Var7, c39Var7.getContext(), c39Var7.b, c39Var7.a.c, vxb.a1(c39Var7.c), (byte) 1);
                                        b39Var2.j2(savedStarGift6, null);
                                        b39Var2.K1();
                                        return;
                                    default:
                                        c39 c39Var8 = c39Var2;
                                        b39 b39Var3 = new b39(c39Var8, c39Var8.getContext(), c39Var8.b, c39Var8.a.c, vxb.a1(c39Var8.c), (byte) 2);
                                        b39Var3.j2(savedStarGift6, null);
                                        b39Var3.X1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        c39Var2 = c39Var;
                        savedStarGift2 = savedStarGift;
                        h35Var2 = h35Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (ipaVar.c() && c39Var2.d) {
                            L.b(2131232808, fi6.M0(2131749981, null), new s29(c39Var2, (byte) 3), false);
                        }
                    }
                    if (p4b.D1(i6, ipaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232234;
                            i2 = 2131749918;
                        } else {
                            i = 2131231840;
                            i2 = 2131750136;
                        }
                        z = false;
                        L.b(i, fi6.M0(i2, str), new ra8(c39Var2, savedStarGift2, h35Var2, (byte) 20), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (ri3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == wkc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231914, fi6.M0(2131749855, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        c39 c39Var6 = c39Var2;
                                        b39 b39Var = new b39(c39Var6, c39Var6.getContext(), c39Var6.b, c39Var6.a.c, vxb.a1(c39Var6.c), (byte) 0);
                                        b39Var.j2(savedStarGift6, null);
                                        b39Var.x2(false);
                                        return;
                                    case 1:
                                        c39 c39Var7 = c39Var2;
                                        b39 b39Var2 = new b39(c39Var7, c39Var7.getContext(), c39Var7.b, c39Var7.a.c, vxb.a1(c39Var7.c), (byte) 1);
                                        b39Var2.j2(savedStarGift6, null);
                                        b39Var2.K1();
                                        return;
                                    default:
                                        c39 c39Var8 = c39Var2;
                                        b39 b39Var3 = new b39(c39Var8, c39Var8.getContext(), c39Var8.b, c39Var8.a.c, vxb.a1(c39Var8.c), (byte) 2);
                                        b39Var3.j2(savedStarGift6, null);
                                        b39Var3.X1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (q6bVar.h() && c39Var2.d) {
                        L.b(2131232339, fi6.M0(2131749987, str), new ra8(c39Var2, savedStarGift2, L, (byte) 21), z2);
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
                        h35Var2.E.getImageReceiver().w0(z2);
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
        zhc zhcVar = (zhc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        c39 c39Var = this.a;
        ipa ipaVar = c39Var.a;
        int i = c39Var.b;
        if (c39Var.e != null) {
            Object obj3 = zhcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (c39Var.h) {
                    if (!c39Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = c39Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (c39Var.e.r(savedStarGift, z2, true)) {
                            m41.b0(ipaVar.a).Q(2131623982, 36, fi6.H(',', "GiftsPinLimit", ij7.s1(i).n4.S1.f())).j();
                        }
                        if (!z) {
                            c39Var.f.A0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                p4b p4bVar = new p4b(c39Var.getContext(), c39Var.b, ipaVar.c, vxb.a1(c39Var.c), null);
                p4bVar.i3 = new s29(c39Var, (byte) 2);
                p4bVar.L2 = new me8(c39Var, savedStarGift, (byte) 16);
                p4bVar.j2(savedStarGift, c39Var.e);
                p4bVar.show();
            }
        }
    }
}
