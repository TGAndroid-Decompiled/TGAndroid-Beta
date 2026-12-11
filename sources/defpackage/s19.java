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
public final class s19 implements vkc, wkc {
    public final z19 a;

    public s19(z19 z19Var) {
        this.a = z19Var;
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        z19 z19Var;
        TL_stars.SavedStarGift savedStarGift;
        u25 u25Var;
        final z19 z19Var2;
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
        String M0;
        int i5;
        u25 u25Var3;
        LinearLayout linearLayout;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        z19 z19Var3 = this.a;
        int i6 = z19Var3.b;
        aoa aoaVar = z19Var3.a;
        boolean z7 = false;
        if (z19Var3.e != null) {
            if (view instanceof u25) {
                Object obj = ggcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    u25 u25Var4 = (u25) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = aoaVar.a;
                    e5b e5bVar = aoaVar.e;
                    uz5 L = uz5.L(eVar, view);
                    aoaVar.K = L;
                    if (e5bVar.h()) {
                        if (!z19Var3.d) {
                            e5bVar.d().size();
                        }
                        uz5 M = L.M();
                        M.b(2131231246, jh6.M0(2131753742, null), new vo1(L, (byte) 2), false);
                        M.k();
                        al3 al3Var = new al3(z19Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout2 = new LinearLayout(z19Var3.getContext());
                        al3Var.addView(linearLayout2);
                        linearLayout2.setOrientation(1);
                        boolean z8 = true;
                        M.r(al3Var, b1f.o(-1, -2));
                        if (e5bVar.d().size() + 1 < li7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, z19Var3.c, z19Var3.getContext(), false, false);
                            c8Var.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
                            int i7 = jwb.E8;
                            c8Var.c(i7, jwb.F8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(jh6.M0(2131750051, null), 2131231833, null);
                            c8Var.setOnClickListener(new n15(z19Var3, L, savedStarGift4, (byte) 17));
                            linearLayout2.addView(c8Var, b1f.o(-1, -2));
                        }
                        ArrayList d = e5bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = e5bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    u25Var3 = u25Var4;
                                    if (o5b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        linearLayout = linearLayout2;
                                        z6 = z8;
                                        break;
                                    }
                                    u25Var4 = u25Var3;
                                    i10 = i11;
                                } else {
                                    u25Var3 = u25Var4;
                                    linearLayout = linearLayout2;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, z19Var3.c, z19Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            z19 z19Var4 = z19Var3;
                            c8Var2.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
                            int i12 = jwb.E8;
                            c8Var2.c(i12, jwb.F8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                pm pmVar = new pm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new hd(pmVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, pmVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                c8Var2.k(tL_starGiftCollection.title, 2131232166, null);
                            }
                            ArrayList arrayList = d;
                            int i13 = size;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            c8Var2.setOnClickListener(new pa7(z19Var4, z6, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout.addView(c8Var2, b1f.o(-1, -2));
                            linearLayout2 = linearLayout;
                            z19Var3 = z19Var4;
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = i13;
                            i8 = i9;
                            u25Var4 = u25Var3;
                            z8 = true;
                            z7 = false;
                        }
                        z19Var = z19Var3;
                        savedStarGift = savedStarGift4;
                        u25Var = u25Var4;
                        L.b(2131232056, jh6.M0(2131750350, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        z19Var = z19Var3;
                        savedStarGift = savedStarGift4;
                        u25Var = u25Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (aoaVar.c() && !z19Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = jh6.M0(2131749825, null);
                                i5 = 2131232423;
                            } else {
                                str = null;
                                M0 = jh6.M0(2131750030, null);
                                i5 = 2131232303;
                            }
                            z19 z19Var5 = z19Var;
                            int i14 = i5;
                            z19Var2 = z19Var5;
                            savedStarGift2 = savedStarGift;
                            u25Var2 = u25Var;
                            z2 = true;
                            L.b(i14, M0, new ex8(z19Var2, savedStarGift2, u25Var2, view, (byte) 5), false);
                            L.l(2131232808, jh6.M0(2131749985, str), new p19(z19Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            z19Var2 = z19Var;
                            savedStarGift2 = savedStarGift;
                            u25Var2 = u25Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (aoaVar.c() && z19Var2.d) {
                                L.b(2131232808, jh6.M0(2131749985, null), new p19(z19Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = li7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (d3b.D1(i6, fi3.n(tL_starGiftUnique.owner_id))) {
                            if (d3b.F1(i6, tL_starGiftUnique)) {
                                i3 = 2131231910;
                                i4 = 2131749820;
                            } else {
                                i3 = 2131231932;
                                i4 = 2131749783;
                            }
                            L.b(i3, jh6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            z19 z19Var6 = z19Var2;
                                            y19 y19Var = new y19(z19Var6, z19Var6.getContext(), z19Var6.b, z19Var6.a.c, jwb.b1(z19Var6.c), (byte) 0);
                                            y19Var.k2(savedStarGift6, null);
                                            y19Var.y2(false);
                                            return;
                                        case 1:
                                            z19 z19Var7 = z19Var2;
                                            y19 y19Var2 = new y19(z19Var7, z19Var7.getContext(), z19Var7.b, z19Var7.a.c, jwb.b1(z19Var7.c), (byte) 1);
                                            y19Var2.k2(savedStarGift6, null);
                                            y19Var2.K1();
                                            return;
                                        default:
                                            z19 z19Var8 = z19Var2;
                                            y19 y19Var3 = new y19(z19Var8, z19Var8.getContext(), z19Var8.b, z19Var8.a.c, jwb.b1(z19Var8.c), (byte) 2);
                                            y19Var3.k2(savedStarGift6, null);
                                            y19Var3.X1();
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
                        L.l(2131232214, jh6.M0(2131751721, str), new iz8(z19Var2, str2, (byte) 6), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = jh6.M0(2131745109, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232373, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        z19 z19Var6 = z19Var2;
                                        y19 y19Var = new y19(z19Var6, z19Var6.getContext(), z19Var6.b, z19Var6.a.c, jwb.b1(z19Var6.c), (byte) 0);
                                        y19Var.k2(savedStarGift6, null);
                                        y19Var.y2(false);
                                        return;
                                    case 1:
                                        z19 z19Var7 = z19Var2;
                                        y19 y19Var2 = new y19(z19Var7, z19Var7.getContext(), z19Var7.b, z19Var7.a.c, jwb.b1(z19Var7.c), (byte) 1);
                                        y19Var2.k2(savedStarGift6, null);
                                        y19Var2.K1();
                                        return;
                                    default:
                                        z19 z19Var8 = z19Var2;
                                        y19 y19Var3 = new y19(z19Var8, z19Var8.getContext(), z19Var8.b, z19Var8.a.c, jwb.b1(z19Var8.c), (byte) 2);
                                        y19Var3.k2(savedStarGift6, null);
                                        y19Var3.X1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        z19Var2 = z19Var;
                        savedStarGift2 = savedStarGift;
                        u25Var2 = u25Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (aoaVar.c() && z19Var2.d) {
                            L.b(2131232808, jh6.M0(2131749985, null), new p19(z19Var2, (byte) 3), false);
                        }
                    }
                    if (d3b.D1(i6, aoaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232234;
                            i2 = 2131749922;
                        } else {
                            i = 2131231840;
                            i2 = 2131750140;
                        }
                        z = false;
                        L.b(i, jh6.M0(i2, str), new p98(z19Var2, savedStarGift2, u25Var2, (byte) 18), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (fi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == djc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231914, jh6.M0(2131749859, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift6 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        z19 z19Var6 = z19Var2;
                                        y19 y19Var = new y19(z19Var6, z19Var6.getContext(), z19Var6.b, z19Var6.a.c, jwb.b1(z19Var6.c), (byte) 0);
                                        y19Var.k2(savedStarGift6, null);
                                        y19Var.y2(false);
                                        return;
                                    case 1:
                                        z19 z19Var7 = z19Var2;
                                        y19 y19Var2 = new y19(z19Var7, z19Var7.getContext(), z19Var7.b, z19Var7.a.c, jwb.b1(z19Var7.c), (byte) 1);
                                        y19Var2.k2(savedStarGift6, null);
                                        y19Var2.K1();
                                        return;
                                    default:
                                        z19 z19Var8 = z19Var2;
                                        y19 y19Var3 = new y19(z19Var8, z19Var8.getContext(), z19Var8.b, z19Var8.a.c, jwb.b1(z19Var8.c), (byte) 2);
                                        y19Var3.k2(savedStarGift6, null);
                                        y19Var3.X1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (e5bVar.h() && z19Var2.d) {
                        L.b(2131232339, jh6.M0(2131749991, str), new p98(z19Var2, savedStarGift2, L, (byte) 19), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = am.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - am.M(32.0f);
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

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ggc ggcVar = (ggc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        z19 z19Var = this.a;
        aoa aoaVar = z19Var.a;
        int i = z19Var.b;
        if (z19Var.e != null) {
            Object obj3 = ggcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (z19Var.h) {
                    if (!z19Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = z19Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (z19Var.e.r(savedStarGift, z2, true)) {
                            m41.b0(aoaVar.a).Q(2131623982, 36, jh6.H(',', "GiftsPinLimit", li7.s1(i).n4.T1.f())).j();
                        }
                        if (!z) {
                            z19Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                d3b d3bVar = new d3b(z19Var.getContext(), z19Var.b, aoaVar.c, jwb.b1(z19Var.c), null);
                d3bVar.i3 = new p19(z19Var, (byte) 2);
                d3bVar.L2 = new ld8(z19Var, savedStarGift, (byte) 15);
                d3bVar.k2(savedStarGift, z19Var.e);
                d3bVar.show();
            }
        }
    }
}
