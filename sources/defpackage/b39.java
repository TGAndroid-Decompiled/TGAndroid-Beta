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
public final class b39 implements anc, bnc {
    public final i39 a;

    public b39(i39 i39Var) {
        this.a = i39Var;
    }

    @Override
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        i39 i39Var;
        final TL_stars.SavedStarGift savedStarGift;
        m35 m35Var;
        final i39 i39Var2;
        m35 m35Var2;
        String str;
        boolean z2;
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
        m35 m35Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift2;
        i39 i39Var3 = this.a;
        int i6 = i39Var3.b;
        opa opaVar = i39Var3.a;
        boolean z7 = false;
        if (i39Var3.e != null) {
            if (view instanceof m35) {
                Object obj = kicVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    m35 m35Var4 = (m35) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = opaVar.a;
                    w6b w6bVar = opaVar.e;
                    v06 L = v06.L(eVar, view);
                    opaVar.K = L;
                    if (w6bVar.h()) {
                        if (!i39Var3.d) {
                            w6bVar.d().size();
                        }
                        v06 M = L.M();
                        M.b(2131231246, ki6.M0(2131753742, null), new uo1(L, (byte) 2), false);
                        M.k();
                        ol3 ol3Var = new ol3(i39Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(i39Var3.getContext());
                        ol3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(ol3Var, l3f.o(-1, -2));
                        if (w6bVar.d().size() + 1 < oj7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, i39Var3.c, i39Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i7 = gyb.y8;
                            c8Var.c(i7, gyb.z8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(ki6.M0(2131750047, null), 2131231833, null);
                            c8Var.setOnClickListener(new wx4(i39Var3, L, savedStarGift3, (byte) 18));
                            linearLayout.addView(c8Var, l3f.o(-1, -2));
                        }
                        ArrayList d = w6bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = w6bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    m35Var3 = m35Var4;
                                    if (g7b.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                        z6 = z8;
                                        break;
                                    }
                                    m35Var4 = m35Var3;
                                    i10 = i11;
                                } else {
                                    m35Var3 = m35Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, i39Var3.c, i39Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            i39 i39Var4 = i39Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i12 = gyb.y8;
                            c8Var2.c(i12, gyb.z8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                qm qmVar = new qm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new id(qmVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, qmVar);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, 2131232166, null);
                            }
                            ArrayList arrayList = d;
                            LinearLayout linearLayout2 = linearLayout;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new rb7(i39Var4, z6, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout2.addView(c8Var2, l3f.o(-1, -2));
                            linearLayout = linearLayout2;
                            savedStarGift3 = savedStarGift4;
                            i39Var3 = i39Var4;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            m35Var4 = m35Var3;
                            z8 = true;
                            z7 = false;
                        }
                        i39Var = i39Var3;
                        savedStarGift = savedStarGift3;
                        m35Var = m35Var4;
                        L.b(2131232056, ki6.M0(2131750346, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        i39Var = i39Var3;
                        savedStarGift = savedStarGift3;
                        m35Var = m35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (opaVar.c() && !i39Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ki6.M0(2131749821, null);
                                i5 = 2131232423;
                            } else {
                                str = null;
                                M0 = ki6.M0(2131750026, null);
                                i5 = 2131232303;
                            }
                            i39 i39Var5 = i39Var;
                            int i13 = i5;
                            i39Var2 = i39Var5;
                            m35Var2 = m35Var;
                            L.b(i13, M0, new iy8(i39Var2, savedStarGift, m35Var2, view, (byte) 6), false);
                            L.l(2131232808, ki6.M0(2131749981, str), new y29(i39Var2, (byte) 0), savedStarGift.pinned_to_top);
                        } else {
                            i39Var2 = i39Var;
                            m35Var2 = m35Var;
                            str = null;
                            if (opaVar.c() && i39Var2.d) {
                                L.b(2131232808, ki6.M0(2131749981, null), new y29(i39Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = oj7.s1(i6).P2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (v4b.D1(i6, si3.n(tL_starGiftUnique.owner_id))) {
                            if (v4b.F1(i6, tL_starGiftUnique)) {
                                i3 = 2131231910;
                                i4 = 2131749816;
                            } else {
                                i3 = 2131231932;
                                i4 = 2131749779;
                            }
                            L.b(i3, ki6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b) {
                                        case 0:
                                            i39 i39Var6 = i39Var2;
                                            h39 h39Var = new h39(i39Var6, i39Var6.getContext(), i39Var6.b, i39Var6.a.c, gyb.a1(i39Var6.c), (byte) 0);
                                            h39Var.j2(savedStarGift5, null);
                                            h39Var.x2(false);
                                            return;
                                        case 1:
                                            i39 i39Var7 = i39Var2;
                                            h39 h39Var2 = new h39(i39Var7, i39Var7.getContext(), i39Var7.b, i39Var7.a.c, gyb.a1(i39Var7.c), (byte) 1);
                                            h39Var2.j2(savedStarGift5, null);
                                            h39Var2.K1();
                                            return;
                                        default:
                                            i39 i39Var8 = i39Var2;
                                            h39 h39Var3 = new h39(i39Var8, i39Var8.getContext(), i39Var8.b, i39Var8.a.c, gyb.a1(i39Var8.c), (byte) 2);
                                            h39Var3.j2(savedStarGift5, null);
                                            h39Var3.X1();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (str2 != null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.l(2131232214, ki6.M0(2131751721, str), new zz8(i39Var2, str2, (byte) 7), z4);
                        if (str2 != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        L.l(2131232373, ki6.M0(2131745093, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        i39 i39Var6 = i39Var2;
                                        h39 h39Var = new h39(i39Var6, i39Var6.getContext(), i39Var6.b, i39Var6.a.c, gyb.a1(i39Var6.c), (byte) 0);
                                        h39Var.j2(savedStarGift5, null);
                                        h39Var.x2(false);
                                        return;
                                    case 1:
                                        i39 i39Var7 = i39Var2;
                                        h39 h39Var2 = new h39(i39Var7, i39Var7.getContext(), i39Var7.b, i39Var7.a.c, gyb.a1(i39Var7.c), (byte) 1);
                                        h39Var2.j2(savedStarGift5, null);
                                        h39Var2.K1();
                                        return;
                                    default:
                                        i39 i39Var8 = i39Var2;
                                        h39 h39Var3 = new h39(i39Var8, i39Var8.getContext(), i39Var8.b, i39Var8.a.c, gyb.a1(i39Var8.c), (byte) 2);
                                        h39Var3.j2(savedStarGift5, null);
                                        h39Var3.X1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        i39Var2 = i39Var;
                        m35Var2 = m35Var;
                        str = null;
                        if (opaVar.c() && i39Var2.d) {
                            L.b(2131232808, ki6.M0(2131749981, null), new y29(i39Var2, (byte) 3), false);
                        }
                    }
                    if (v4b.D1(i6, opaVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = 2131232234;
                            i2 = 2131749918;
                        } else {
                            i = 2131231840;
                            i2 = 2131750136;
                        }
                        z = false;
                        L.b(i, ki6.M0(i2, str), new xa8(i39Var2, savedStarGift, m35Var2, (byte) 20), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (si3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == ilc.h(i6).e()) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231914, ki6.M0(2131749855, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        i39 i39Var6 = i39Var2;
                                        h39 h39Var = new h39(i39Var6, i39Var6.getContext(), i39Var6.b, i39Var6.a.c, gyb.a1(i39Var6.c), (byte) 0);
                                        h39Var.j2(savedStarGift5, null);
                                        h39Var.x2(false);
                                        return;
                                    case 1:
                                        i39 i39Var7 = i39Var2;
                                        h39 h39Var2 = new h39(i39Var7, i39Var7.getContext(), i39Var7.b, i39Var7.a.c, gyb.a1(i39Var7.c), (byte) 1);
                                        h39Var2.j2(savedStarGift5, null);
                                        h39Var2.K1();
                                        return;
                                    default:
                                        i39 i39Var8 = i39Var2;
                                        h39 h39Var3 = new h39(i39Var8, i39Var8.getContext(), i39Var8.b, i39Var8.a.c, gyb.a1(i39Var8.c), (byte) 2);
                                        h39Var3.j2(savedStarGift5, null);
                                        h39Var3.X1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (w6bVar.h() && i39Var2.d) {
                        z2 = true;
                        L.b(2131232339, ki6.M0(2131749987, str), new xa8(i39Var2, savedStarGift, L, (byte) 21), true);
                        L.H();
                        L.u();
                    } else {
                        z2 = true;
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
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        m35Var2.E.getImageReceiver().w0(true);
                        z7 = true;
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
        kic kicVar = (kic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        i39 i39Var = this.a;
        opa opaVar = i39Var.a;
        int i = i39Var.b;
        if (i39Var.e != null) {
            Object obj3 = kicVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (i39Var.h) {
                    if (!i39Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = i39Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (i39Var.e.r(savedStarGift, z2, true)) {
                            m41.b0(opaVar.a).Q(2131623982, 36, ki6.H(',', "GiftsPinLimit", oj7.s1(i).n4.S1.f())).j();
                        }
                        if (!z) {
                            i39Var.f.A0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                v4b v4bVar = new v4b(i39Var.getContext(), i39Var.b, opaVar.c, gyb.a1(i39Var.c), null);
                v4bVar.i3 = new y29(i39Var, (byte) 2);
                v4bVar.L2 = new se8(i39Var, savedStarGift, (byte) 16);
                v4bVar.j2(savedStarGift, i39Var.e);
                v4bVar.show();
            }
        }
    }
}
