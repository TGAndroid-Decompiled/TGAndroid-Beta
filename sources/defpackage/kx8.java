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
public final class kx8 implements lgc, mgc {
    public final px8 a;

    public kx8(px8 px8Var) {
        this.a = px8Var;
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        px8 px8Var;
        TL_stars.SavedStarGift savedStarGift;
        kz4 kz4Var;
        final px8 px8Var2;
        final TL_stars.SavedStarGift savedStarGift2;
        kz4 kz4Var2;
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
        kz4 kz4Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift3;
        px8 px8Var3 = this.a;
        int i6 = px8Var3.b;
        wja wjaVar = px8Var3.a;
        boolean z7 = false;
        if (px8Var3.e != null) {
            if (view instanceof kz4) {
                Object obj = accVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    kz4 kz4Var4 = (kz4) view;
                    TL_stars.SavedStarGift savedStarGift4 = (TL_stars.SavedStarGift) obj;
                    e eVar = wjaVar.a;
                    t0b t0bVar = wjaVar.e;
                    jw5 L = jw5.L(eVar, view);
                    wjaVar.J = L;
                    if (t0bVar.h()) {
                        if (!px8Var3.d) {
                            t0bVar.d().size();
                        }
                        jw5 M = L.M();
                        M.b(2131231246, xd6.M0(2131753741, null), new xn1(L, (byte) 2), false);
                        M.k();
                        fj3 fj3Var = new fj3(px8Var3.getContext(), (byte) 5);
                        LinearLayout linearLayout = new LinearLayout(px8Var3.getContext());
                        fj3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(fj3Var, rwe.o(-1, -2));
                        if (t0bVar.d().size() + 1 < ef7.s1(i6).l4.z.f()) {
                            a8 a8Var = new a8(0, px8Var3.c, px8Var3.getContext(), false, false);
                            a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
                            int i7 = xrb.E8;
                            a8Var.c(i7, xrb.F8);
                            a8Var.h(0.12f, i7);
                            a8Var.j(xd6.M0(2131750049, null), 2131231832, null);
                            a8Var.setOnClickListener(new dy4(px8Var3, L, savedStarGift4, (byte) 17));
                            linearLayout.addView(a8Var, rwe.o(-1, -2));
                        }
                        ArrayList d = t0bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r9 = t0bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r9.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r9.get(i10);
                                    int i11 = i10 + 1;
                                    kz4Var3 = kz4Var4;
                                    if (e1b.h((TL_stars.SavedStarGift) obj2, savedStarGift4)) {
                                        z6 = z8;
                                        break;
                                    }
                                    kz4Var4 = kz4Var3;
                                    i10 = i11;
                                } else {
                                    kz4Var3 = kz4Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, px8Var3.c, px8Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            px8 px8Var4 = px8Var3;
                            a8Var2.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
                            int i12 = xrb.E8;
                            a8Var2.c(i12, xrb.F8);
                            a8Var2.h(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                wl wlVar = new wl(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = a8Var2.getImageView();
                                savedStarGift3 = savedStarGift4;
                                imageView.addOnAttachStateChangeListener(new xc(wlVar, z8 ? (byte) 1 : (byte) 0));
                                a8Var2.j(tL_starGiftCollection.title, 0, wlVar);
                            } else {
                                savedStarGift3 = savedStarGift4;
                                a8Var2.j(tL_starGiftCollection.title, 2131232164, null);
                            }
                            ArrayList arrayList = d;
                            TL_stars.SavedStarGift savedStarGift5 = savedStarGift3;
                            boolean z9 = z6;
                            LinearLayout linearLayout2 = linearLayout;
                            a8Var2.setOnClickListener(new n77(px8Var4, z9, tL_starGiftCollection, savedStarGift5, L, (byte) 1));
                            linearLayout2.addView(a8Var2, rwe.o(-1, -2));
                            savedStarGift4 = savedStarGift5;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            z8 = true;
                            z7 = false;
                            px8Var3 = px8Var4;
                            linearLayout = linearLayout2;
                            kz4Var4 = kz4Var3;
                        }
                        px8Var = px8Var3;
                        savedStarGift = savedStarGift4;
                        kz4Var = kz4Var4;
                        L.b(2131232054, xd6.M0(2131750348, null), new b10(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        px8Var = px8Var3;
                        savedStarGift = savedStarGift4;
                        kz4Var = kz4Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (wjaVar.c() && !px8Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str3 = null;
                                M0 = xd6.M0(2131749822, null);
                                i5 = 2131232421;
                            } else {
                                str3 = null;
                                M0 = xd6.M0(2131750028, null);
                                i5 = 2131232301;
                            }
                            int i13 = i5;
                            TL_stars.SavedStarGift savedStarGift6 = savedStarGift;
                            str = str3;
                            savedStarGift2 = savedStarGift6;
                            px8Var2 = px8Var;
                            kz4Var2 = kz4Var;
                            z2 = true;
                            L.b(i13, M0, new at8(px8Var2, savedStarGift2, kz4Var2, view, (byte) 5), false);
                            L.l(2131232800, xd6.M0(2131749983, str), new fx8(px8Var2, (byte) 0), savedStarGift2.pinned_to_top);
                        } else {
                            px8Var2 = px8Var;
                            savedStarGift2 = savedStarGift;
                            kz4Var2 = kz4Var;
                            z2 = true;
                            z2 = true;
                            z2 = true;
                            str = null;
                            if (wjaVar.c() && px8Var2.d) {
                                L.b(2131232800, xd6.M0(2131749983, null), new fx8(px8Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ef7.s1(i6).N2 + "/nft/" + savedStarGift2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (sya.H1(i6, ig3.n(tL_starGiftUnique.owner_id))) {
                            if (sya.J1(i6, tL_starGiftUnique)) {
                                i3 = 2131231909;
                                i4 = 2131749817;
                            } else {
                                i3 = 2131231931;
                                i4 = 2131749780;
                            }
                            L.b(i3, xd6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                    switch (b) {
                                        case 0:
                                            px8 px8Var5 = px8Var2;
                                            ox8 ox8Var = new ox8(px8Var5, px8Var5.getContext(), px8Var5.b, px8Var5.a.c, px8Var5.c, (byte) 0);
                                            ox8Var.o2(savedStarGift7, null);
                                            ox8Var.B2(false);
                                            return;
                                        case 1:
                                            px8 px8Var6 = px8Var2;
                                            ox8 ox8Var2 = new ox8(px8Var6, px8Var6.getContext(), px8Var6.b, px8Var6.a.c, px8Var6.c, (byte) 1);
                                            ox8Var2.o2(savedStarGift7, null);
                                            ox8Var2.O1();
                                            return;
                                        default:
                                            px8 px8Var7 = px8Var2;
                                            ox8 ox8Var3 = new ox8(px8Var7, px8Var7.getContext(), px8Var7.b, px8Var7.a.c, px8Var7.c, (byte) 2);
                                            ox8Var3.o2(savedStarGift7, null);
                                            ox8Var3.b2();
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
                        L.l(2131232212, xd6.M0(2131751719, str), new er8(px8Var2, str2, (byte) 22), z4);
                        if (str2 != null) {
                            z5 = z2 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = xd6.M0(2131745179, str);
                        final byte b = z2 ? (byte) 1 : (byte) 0;
                        L.l(2131232371, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        px8 px8Var5 = px8Var2;
                                        ox8 ox8Var = new ox8(px8Var5, px8Var5.getContext(), px8Var5.b, px8Var5.a.c, px8Var5.c, (byte) 0);
                                        ox8Var.o2(savedStarGift7, null);
                                        ox8Var.B2(false);
                                        return;
                                    case 1:
                                        px8 px8Var6 = px8Var2;
                                        ox8 ox8Var2 = new ox8(px8Var6, px8Var6.getContext(), px8Var6.b, px8Var6.a.c, px8Var6.c, (byte) 1);
                                        ox8Var2.o2(savedStarGift7, null);
                                        ox8Var2.O1();
                                        return;
                                    default:
                                        px8 px8Var7 = px8Var2;
                                        ox8 ox8Var3 = new ox8(px8Var7, px8Var7.getContext(), px8Var7.b, px8Var7.a.c, px8Var7.c, (byte) 2);
                                        ox8Var3.o2(savedStarGift7, null);
                                        ox8Var3.b2();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        px8Var2 = px8Var;
                        savedStarGift2 = savedStarGift;
                        kz4Var2 = kz4Var;
                        z2 = true;
                        z2 = true;
                        z2 = true;
                        str = null;
                        if (wjaVar.c() && px8Var2.d) {
                            L.b(2131232800, xd6.M0(2131749983, null), new fx8(px8Var2, (byte) 3), false);
                        }
                    }
                    if (sya.H1(i6, wjaVar.c)) {
                        if (savedStarGift2.unsaved) {
                            i = 2131232232;
                            i2 = 2131749919;
                        } else {
                            i = 2131231839;
                            i2 = 2131750138;
                        }
                        z = false;
                        L.b(i, xd6.M0(i2, str), new h98(px8Var2, savedStarGift2, kz4Var2, (byte) 17), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (ig3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == wec.h(i6).e()) {
                            z3 = z2;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231913, xd6.M0(2131749856, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                TL_stars.SavedStarGift savedStarGift7 = savedStarGift2;
                                switch (b2) {
                                    case 0:
                                        px8 px8Var5 = px8Var2;
                                        ox8 ox8Var = new ox8(px8Var5, px8Var5.getContext(), px8Var5.b, px8Var5.a.c, px8Var5.c, (byte) 0);
                                        ox8Var.o2(savedStarGift7, null);
                                        ox8Var.B2(false);
                                        return;
                                    case 1:
                                        px8 px8Var6 = px8Var2;
                                        ox8 ox8Var2 = new ox8(px8Var6, px8Var6.getContext(), px8Var6.b, px8Var6.a.c, px8Var6.c, (byte) 1);
                                        ox8Var2.o2(savedStarGift7, null);
                                        ox8Var2.O1();
                                        return;
                                    default:
                                        px8 px8Var7 = px8Var2;
                                        ox8 ox8Var3 = new ox8(px8Var7, px8Var7.getContext(), px8Var7.b, px8Var7.a.c, px8Var7.c, (byte) 2);
                                        ox8Var3.o2(savedStarGift7, null);
                                        ox8Var3.b2();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (t0bVar.h() && px8Var2.d) {
                        L.b(2131232337, xd6.M0(2131749989, str), new h98(px8Var2, savedStarGift2, L, (byte) 16), z2);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.Q = z2;
                        Point point = hl.q;
                        int min = Math.min(point.x, point.y);
                        L.S = min - hl.M(32.0f);
                        L.T = (int) (min * 0.6f);
                        L.a0 = z2;
                        L.h0 = z2;
                        L.c0();
                        kz4Var2.E.getImageReceiver().w0(z2);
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
        acc accVar = (acc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        px8 px8Var = this.a;
        wja wjaVar = px8Var.a;
        int i = px8Var.b;
        if (px8Var.e != null) {
            Object obj3 = accVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (px8Var.h) {
                    if (!px8Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = px8Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (px8Var.e.q(savedStarGift, z2, true)) {
                            e31.b0(wjaVar.a).Q(2131623982, 36, xd6.H(',', "GiftsPinLimit", ef7.s1(i).l4.S1.f())).j();
                        }
                        if (!z) {
                            px8Var.f.y0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                sya syaVar = new sya(px8Var.getContext(), px8Var.b, wjaVar.c, px8Var.c, null);
                syaVar.i3 = new fx8(px8Var, (byte) 2);
                syaVar.M2 = new rb8(px8Var, savedStarGift, (byte) 15);
                syaVar.o2(savedStarGift, px8Var.e);
                syaVar.show();
            }
        }
    }
}
