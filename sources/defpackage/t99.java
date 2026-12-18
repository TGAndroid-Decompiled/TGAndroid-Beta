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
public final class t99 implements wvc, xvc {
    public final aa9 a;

    public t99(aa9 aa9Var) {
        this.a = aa9Var;
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        aa9 aa9Var;
        final TL_stars.SavedStarGift savedStarGift;
        o75 o75Var;
        final aa9 aa9Var2;
        o75 o75Var2;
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
        o75 o75Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift2;
        aa9 aa9Var3 = this.a;
        int i6 = aa9Var3.b;
        mxa mxaVar = aa9Var3.a;
        boolean z7 = false;
        if (aa9Var3.e != null) {
            if (view instanceof o75) {
                Object obj = zqcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    o75 o75Var4 = (o75) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = mxaVar.a;
                    qeb qebVar = mxaVar.e;
                    y56 L = y56.L(eVar, view);
                    mxaVar.N = L;
                    if (qebVar.h()) {
                        if (!aa9Var3.d) {
                            qebVar.d().size();
                        }
                        y56 M = L.M();
                        M.b(2131231248, on6.M0(2131753742, null), new aq1(L, (byte) 2), false);
                        M.k();
                        bo3 bo3Var = new bo3(aa9Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(aa9Var3.getContext());
                        bo3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(bo3Var, zdf.o(-1, -2));
                        if (qebVar.d().size() + 1 < ep7.s1(i6).q4.C.f()) {
                            c8 c8Var = new c8(0, aa9Var3.c, aa9Var3.getContext(), false, false);
                            c8Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                            int i7 = j6c.y8;
                            c8Var.c(i7, j6c.z8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(on6.M0(2131750023, null), 2131231837, null);
                            c8Var.setOnClickListener(new i65(aa9Var3, L, savedStarGift3, (byte) 17));
                            linearLayout.addView(c8Var, zdf.o(-1, -2));
                        }
                        ArrayList d = qebVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = qebVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    o75Var3 = o75Var4;
                                    if (afb.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                        z6 = z8;
                                        break;
                                    }
                                    o75Var4 = o75Var3;
                                    i10 = i11;
                                } else {
                                    o75Var3 = o75Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, aa9Var3.c, aa9Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            aa9 aa9Var4 = aa9Var3;
                            c8Var2.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                            int i12 = j6c.y8;
                            c8Var2.c(i12, j6c.z8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                rm rmVar = new rm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new jd(rmVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, rmVar);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, 2131232170, null);
                            }
                            ArrayList arrayList = d;
                            LinearLayout linearLayout2 = linearLayout;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new hh7(aa9Var4, z6, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout2.addView(c8Var2, zdf.o(-1, -2));
                            linearLayout = linearLayout2;
                            savedStarGift3 = savedStarGift4;
                            aa9Var3 = aa9Var4;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            o75Var4 = o75Var3;
                            z8 = true;
                            z7 = false;
                        }
                        aa9Var = aa9Var3;
                        savedStarGift = savedStarGift3;
                        o75Var = o75Var4;
                        L.b(2131232060, on6.M0(2131750322, null), new t20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        aa9Var = aa9Var3;
                        savedStarGift = savedStarGift3;
                        o75Var = o75Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (mxaVar.c() && !aa9Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = on6.M0(2131749797, null);
                                i5 = 2131232427;
                            } else {
                                str = null;
                                M0 = on6.M0(2131750002, null);
                                i5 = 2131232307;
                            }
                            aa9 aa9Var5 = aa9Var;
                            int i13 = i5;
                            aa9Var2 = aa9Var5;
                            o75Var2 = o75Var;
                            L.b(i13, M0, new y49(aa9Var2, savedStarGift, o75Var2, view, (byte) 7), false);
                            L.l(2131232812, on6.M0(2131749957, str), new q99(aa9Var2, (byte) 0), savedStarGift.pinned_to_top);
                        } else {
                            aa9Var2 = aa9Var;
                            o75Var2 = o75Var;
                            str = null;
                            if (mxaVar.c() && aa9Var2.d) {
                                L.b(2131232812, on6.M0(2131749957, null), new q99(aa9Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = ep7.s1(i6).S2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (pcb.E1(i6, gl3.n(tL_starGiftUnique.owner_id))) {
                            if (pcb.G1(i6, tL_starGiftUnique)) {
                                i3 = 2131231914;
                                i4 = 2131749792;
                            } else {
                                i3 = 2131231936;
                                i4 = 2131749755;
                            }
                            L.b(i3, on6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b) {
                                        case 0:
                                            aa9 aa9Var6 = aa9Var2;
                                            z99 z99Var = new z99(aa9Var6, aa9Var6.getContext(), aa9Var6.b, aa9Var6.a.c, j6c.a1(aa9Var6.c), (byte) 0);
                                            z99Var.k2(savedStarGift5, null);
                                            z99Var.A2(false);
                                            return;
                                        case 1:
                                            aa9 aa9Var7 = aa9Var2;
                                            z99 z99Var2 = new z99(aa9Var7, aa9Var7.getContext(), aa9Var7.b, aa9Var7.a.c, j6c.a1(aa9Var7.c), (byte) 1);
                                            z99Var2.k2(savedStarGift5, null);
                                            z99Var2.L1();
                                            return;
                                        default:
                                            aa9 aa9Var8 = aa9Var2;
                                            z99 z99Var3 = new z99(aa9Var8, aa9Var8.getContext(), aa9Var8.b, aa9Var8.a.c, j6c.a1(aa9Var8.c), (byte) 2);
                                            z99Var3.k2(savedStarGift5, null);
                                            z99Var3.Y1();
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
                        L.l(2131232218, on6.M0(2131751721, str), new k39(aa9Var2, str2, (byte) 20), z4);
                        if (str2 != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        L.l(2131232377, on6.M0(2131745057, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        aa9 aa9Var6 = aa9Var2;
                                        z99 z99Var = new z99(aa9Var6, aa9Var6.getContext(), aa9Var6.b, aa9Var6.a.c, j6c.a1(aa9Var6.c), (byte) 0);
                                        z99Var.k2(savedStarGift5, null);
                                        z99Var.A2(false);
                                        return;
                                    case 1:
                                        aa9 aa9Var7 = aa9Var2;
                                        z99 z99Var2 = new z99(aa9Var7, aa9Var7.getContext(), aa9Var7.b, aa9Var7.a.c, j6c.a1(aa9Var7.c), (byte) 1);
                                        z99Var2.k2(savedStarGift5, null);
                                        z99Var2.L1();
                                        return;
                                    default:
                                        aa9 aa9Var8 = aa9Var2;
                                        z99 z99Var3 = new z99(aa9Var8, aa9Var8.getContext(), aa9Var8.b, aa9Var8.a.c, j6c.a1(aa9Var8.c), (byte) 2);
                                        z99Var3.k2(savedStarGift5, null);
                                        z99Var3.Y1();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        aa9Var2 = aa9Var;
                        o75Var2 = o75Var;
                        str = null;
                        if (mxaVar.c() && aa9Var2.d) {
                            L.b(2131232812, on6.M0(2131749957, null), new q99(aa9Var2, (byte) 3), false);
                        }
                    }
                    if (pcb.E1(i6, mxaVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = 2131232238;
                            i2 = 2131749894;
                        } else {
                            i = 2131231844;
                            i2 = 2131750112;
                        }
                        z = false;
                        L.b(i, on6.M0(i2, str), new yf8(aa9Var2, savedStarGift, o75Var2, (byte) 23), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (gl3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == ztc.h(i6).e()) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231918, on6.M0(2131749831, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        aa9 aa9Var6 = aa9Var2;
                                        z99 z99Var = new z99(aa9Var6, aa9Var6.getContext(), aa9Var6.b, aa9Var6.a.c, j6c.a1(aa9Var6.c), (byte) 0);
                                        z99Var.k2(savedStarGift5, null);
                                        z99Var.A2(false);
                                        return;
                                    case 1:
                                        aa9 aa9Var7 = aa9Var2;
                                        z99 z99Var2 = new z99(aa9Var7, aa9Var7.getContext(), aa9Var7.b, aa9Var7.a.c, j6c.a1(aa9Var7.c), (byte) 1);
                                        z99Var2.k2(savedStarGift5, null);
                                        z99Var2.L1();
                                        return;
                                    default:
                                        aa9 aa9Var8 = aa9Var2;
                                        z99 z99Var3 = new z99(aa9Var8, aa9Var8.getContext(), aa9Var8.b, aa9Var8.a.c, j6c.a1(aa9Var8.c), (byte) 2);
                                        z99Var3.k2(savedStarGift5, null);
                                        z99Var3.Y1();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (qebVar.h() && aa9Var2.d) {
                        z2 = true;
                        L.b(2131232343, on6.M0(2131749963, str), new yf8(aa9Var2, savedStarGift, L, (byte) 24), true);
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
                        Point point = cm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - cm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        o75Var2.H.getImageReceiver().v0(true);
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
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zqc zqcVar = (zqc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        aa9 aa9Var = this.a;
        mxa mxaVar = aa9Var.a;
        int i = aa9Var.b;
        if (aa9Var.e != null) {
            Object obj3 = zqcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (aa9Var.h) {
                    if (!aa9Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                            savestargift.stargift = aa9Var.e.h(savedStarGift);
                            savestargift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                        }
                        if (aa9Var.e.r(savedStarGift, z2, true)) {
                            d51.b0(mxaVar.a).Q(2131623982, 36, on6.H(',', "GiftsPinLimit", ep7.s1(i).q4.T1.f())).j();
                        }
                        if (!z) {
                            aa9Var.f.B0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                pcb pcbVar = new pcb(aa9Var.getContext(), aa9Var.b, mxaVar.c, j6c.a1(aa9Var.c), null);
                pcbVar.m3 = new q99(aa9Var, (byte) 2);
                pcbVar.O2 = new kk8(aa9Var, savedStarGift, (byte) 17);
                pcbVar.k2(savedStarGift, aa9Var.e);
                pcbVar.show();
            }
        }
    }
}
