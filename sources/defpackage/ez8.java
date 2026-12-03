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
public final class ez8 implements oic, pic {
    public final lz8 a;

    public ez8(lz8 lz8Var) {
        this.a = lz8Var;
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        lz8 lz8Var;
        TL_stars.SavedStarGift savedStarGift;
        c15 c15Var;
        final lz8 lz8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        c15 c15Var2;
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
        c15 c15Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        lz8 lz8Var3 = this.a;
        int i6 = lz8Var3.b;
        sla slaVar = lz8Var3.a;
        boolean z7 = false;
        if (lz8Var3.e != null) {
            if (view instanceof c15) {
                Object obj = cecVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    c15 c15Var4 = (c15) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = slaVar.a;
                    s2b s2bVar = slaVar.e;
                    dy5 L = dy5.L(eVar, view);
                    slaVar.J = L;
                    if (s2bVar.h()) {
                        if (!lz8Var3.d) {
                            s2bVar.d().size();
                        }
                        dy5 M = L.M();
                        M.b(2131231246, qf6.M0(2131753741, null), new jo1(L, (byte) 2), false);
                        M.k();
                        sk3 sk3Var = new sk3(lz8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout = new LinearLayout(lz8Var3.getContext());
                        sk3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(sk3Var, sye.o(-1, -2));
                        if (s2bVar.d().size() + 1 < ah7.s1(i6).n4.A.f()) {
                            a8 a8Var = new a8(0, lz8Var3.c, lz8Var3.getContext(), false, false);
                            a8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                            int i7 = wtb.E8;
                            a8Var.c(i7, wtb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(qf6.M0(2131750049, null), 2131231832, null);
                            a8Var.setOnClickListener(new vz4(lz8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, sye.o(-1, -2));
                        }
                        ArrayList d = s2bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r9 = s2bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r9.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r9.get(i10);
                                    int i11 = i10 + 1;
                                    c15Var3 = c15Var4;
                                    if (c3b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        z6 = z8;
                                        break;
                                    }
                                    c15Var4 = c15Var3;
                                    i10 = i11;
                                } else {
                                    c15Var3 = c15Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, lz8Var3.c, lz8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            lz8 lz8Var4 = lz8Var3;
                            a8Var2.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                            int i12 = wtb.E8;
                            a8Var2.c(i12, wtb.F8);
                            a8Var2.h(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                em emVar = new em(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new fd(emVar, z8 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, emVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, 2131232164, null);
                            }
                            ArrayList arrayList = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z9 = z6;
                            LinearLayout linearLayout2 = linearLayout;
                            a8Var2.setOnClickListener(new i97(lz8Var4, z9, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout2.addView(a8Var2, sye.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            z8 = true;
                            z7 = false;
                            lz8Var3 = lz8Var4;
                            linearLayout = linearLayout2;
                            c15Var4 = c15Var3;
                        }
                        lz8Var = lz8Var3;
                        savedStarGift = savedStarGift4;
                        c15Var = c15Var4;
                        L.b(2131232054, qf6.M0(2131750348, null), new a20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        lz8Var = lz8Var3;
                        savedStarGift = savedStarGift4;
                        c15Var = c15Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (slaVar.c() && !lz8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = qf6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str3 = null;
                                M0 = qf6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            int i13 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            lz8Var2 = lz8Var;
                            c15Var2 = c15Var;
                            z2 = true;
                            L.b(i13, M0, new uu8(lz8Var2, savedStarGift2, c15Var2, view, (byte) 5), false);
                            L.l(2131232801, qf6.M0(2131749983, str), new bz8(lz8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            lz8Var2 = lz8Var;
                            savedStarGift2 = savedStarGift;
                            c15Var2 = c15Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (slaVar.c() && lz8Var2.d) {
                                L.b(2131232801, qf6.M0(2131749983, null), new bz8(lz8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ah7.s1(i6).P2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (q0b.B1(i6, vh3.n(tL_starGiftUnique.owner_id))) {
                            if (q0b.D1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749817;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749780;
                            }
                            L.b(i3, qf6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            lz8 lz8Var5 = lz8Var2;
                                            kz8 kz8Var = new kz8(lz8Var5, lz8Var5.getContext(), lz8Var5.b, lz8Var5.a.c, lz8Var5.c, (byte) 0);
                                            kz8Var.i2(savedStarGift7, null);
                                            kz8Var.v2(false);
                                            return;
                                        case 1:
                                            lz8 lz8Var6 = lz8Var2;
                                            kz8 kz8Var2 = new kz8(lz8Var6, lz8Var6.getContext(), lz8Var6.b, lz8Var6.a.c, lz8Var6.c, (byte) 1);
                                            kz8Var2.i2(savedStarGift7, null);
                                            kz8Var2.I1();
                                            return;
                                        default:
                                            lz8 lz8Var7 = lz8Var2;
                                            kz8 kz8Var3 = new kz8(lz8Var7, lz8Var7.getContext(), lz8Var7.b, lz8Var7.a.c, lz8Var7.c, (byte) 2);
                                            kz8Var3.i2(savedStarGift7, null);
                                            kz8Var3.V1();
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
                        L.l(2131232212, qf6.M0(2131751719, str), new ns8(lz8Var2, str2, (byte) 23), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = qf6.M0(2131745171, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        lz8 lz8Var5 = lz8Var2;
                                        kz8 kz8Var = new kz8(lz8Var5, lz8Var5.getContext(), lz8Var5.b, lz8Var5.a.c, lz8Var5.c, (byte) 0);
                                        kz8Var.i2(savedStarGift7, null);
                                        kz8Var.v2(false);
                                        return;
                                    case 1:
                                        lz8 lz8Var6 = lz8Var2;
                                        kz8 kz8Var2 = new kz8(lz8Var6, lz8Var6.getContext(), lz8Var6.b, lz8Var6.a.c, lz8Var6.c, (byte) 1);
                                        kz8Var2.i2(savedStarGift7, null);
                                        kz8Var2.I1();
                                        return;
                                    default:
                                        lz8 lz8Var7 = lz8Var2;
                                        kz8 kz8Var3 = new kz8(lz8Var7, lz8Var7.getContext(), lz8Var7.b, lz8Var7.a.c, lz8Var7.c, (byte) 2);
                                        kz8Var3.i2(savedStarGift7, null);
                                        kz8Var3.V1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        lz8Var2 = lz8Var;
                        savedStarGift2 = savedStarGift;
                        c15Var2 = c15Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (slaVar.c() && lz8Var2.d) {
                            L.b(2131232801, qf6.M0(2131749983, null), new bz8(lz8Var2, (byte) 3), false);
                        }
                    }
                    if (q0b.B1(i6, slaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, qf6.M0(i2, str), new bb8(lz8Var2, savedStarGift2, c15Var2, (byte) 16), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (vh3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == ygc.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, qf6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        lz8 lz8Var5 = lz8Var2;
                                        kz8 kz8Var = new kz8(lz8Var5, lz8Var5.getContext(), lz8Var5.b, lz8Var5.a.c, lz8Var5.c, (byte) 0);
                                        kz8Var.i2(savedStarGift7, null);
                                        kz8Var.v2(false);
                                        return;
                                    case 1:
                                        lz8 lz8Var6 = lz8Var2;
                                        kz8 kz8Var2 = new kz8(lz8Var6, lz8Var6.getContext(), lz8Var6.b, lz8Var6.a.c, lz8Var6.c, (byte) 1);
                                        kz8Var2.i2(savedStarGift7, null);
                                        kz8Var2.I1();
                                        return;
                                    default:
                                        lz8 lz8Var7 = lz8Var2;
                                        kz8 kz8Var3 = new kz8(lz8Var7, lz8Var7.getContext(), lz8Var7.b, lz8Var7.a.c, lz8Var7.c, (byte) 2);
                                        kz8Var3.i2(savedStarGift7, null);
                                        kz8Var3.V1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (s2bVar.h() && lz8Var2.d) {
                        L.b(2131232337, qf6.M0(2131749989, str), new bb8(lz8Var2, savedStarGift2, L, (byte) 17), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = pl.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - pl.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        c15Var2.E.getImageReceiver().w0(z2);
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
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        lz8 lz8Var = this.a;
        sla slaVar = lz8Var.a;
        int i = lz8Var.b;
        if (lz8Var.e != null) {
            Object obj3 = cecVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (lz8Var.h) {
                    if (!lz8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = lz8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (lz8Var.e.r(savedStarGift, z2, true)) {
                            c41.b0(slaVar.a).Q(2131623982, 36, qf6.H(',', "GiftsPinLimit", ah7.s1(i).n4.T1.f())).j();
                        }
                        if (!z) {
                            lz8Var.f.z0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                q0b q0bVar = new q0b(lz8Var.getContext(), lz8Var.b, slaVar.c, lz8Var.c, null);
                q0bVar.e3 = new bz8(lz8Var, (byte) 2);
                q0bVar.I2 = new md8(lz8Var, savedStarGift, (byte) 15);
                q0bVar.i2(savedStarGift, lz8Var.e);
                q0bVar.show();
            }
        }
    }
}
