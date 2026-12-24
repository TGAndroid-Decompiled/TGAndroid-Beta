package defpackage;

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.e;
public final class q49 implements aqc, bqc {
    public final x49 a;

    public q49(x49 x49Var) {
        this.a = x49Var;
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        x49 x49Var;
        final TL_stars.SavedStarGift savedStarGift;
        u35 u35Var;
        final x49 x49Var2;
        u35 u35Var2;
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
        u35 u35Var3;
        boolean z6;
        TL_stars.SavedStarGift savedStarGift2;
        x49 x49Var3 = this.a;
        int i6 = x49Var3.b;
        mra mraVar = x49Var3.a;
        boolean z7 = false;
        if (x49Var3.e != null) {
            if (view instanceof u35) {
                Object obj = ykcVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    u35 u35Var4 = (u35) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = mraVar.a;
                    q8b q8bVar = mraVar.e;
                    g16 L = g16.L(eVar, view);
                    mraVar.K = L;
                    if (q8bVar.h()) {
                        if (!x49Var3.d) {
                            q8bVar.d().size();
                        }
                        g16 M = L.M();
                        M.b(2131231248, wi6.M0(2131753742, null), new mo1(L, (byte) 2), false);
                        M.k();
                        nl3 nl3Var = new nl3(x49Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(x49Var3.getContext());
                        nl3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(nl3Var, n6f.o(-1, -2));
                        if (q8bVar.d().size() + 1 < pk7.u1(i6).n4.G.f()) {
                            c8 c8Var = new c8(0, x49Var3.c, x49Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i7 = p0c.y8;
                            c8Var.c(i7, p0c.z8);
                            c8Var.i(0.12f, i7);
                            c8Var.k(wi6.M0(2131750010, null), 2131231837, null);
                            c8Var.setOnClickListener(new p25(x49Var3, L, savedStarGift3, (byte) 17));
                            linearLayout.addView(c8Var, n6f.o(-1, -2));
                        }
                        ArrayList d = q8bVar.d();
                        int size = d.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i8);
                            ?? r11 = q8bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = r11.size();
                            int i10 = z7;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = r11.get(i10);
                                    int i11 = i10 + 1;
                                    u35Var3 = u35Var4;
                                    if (a9b.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                        z6 = z8;
                                        break;
                                    }
                                    u35Var4 = u35Var3;
                                    i10 = i11;
                                } else {
                                    u35Var3 = u35Var4;
                                    z6 = false;
                                    break;
                                }
                            }
                            c8 c8Var2 = new c8(2, x49Var3.c, x49Var3.getContext(), false, false);
                            c8Var2.setChecked(z6);
                            x49 x49Var4 = x49Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i12 = p0c.y8;
                            c8Var2.c(i12, p0c.z8);
                            c8Var2.i(0.12f, i12);
                            if (tL_starGiftCollection.icon != null) {
                                qm qmVar = new qm(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new id(qmVar, z8 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, qmVar);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, 2131232170, null);
                            }
                            ArrayList arrayList = d;
                            LinearLayout linearLayout2 = linearLayout;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new tc7(x49Var4, z6, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout2.addView(c8Var2, n6f.o(-1, -2));
                            linearLayout = linearLayout2;
                            savedStarGift3 = savedStarGift4;
                            x49Var3 = x49Var4;
                            d = arrayList;
                            size = size;
                            i8 = i9;
                            u35Var4 = u35Var3;
                            z8 = true;
                            z7 = false;
                        }
                        x49Var = x49Var3;
                        savedStarGift = savedStarGift3;
                        u35Var = u35Var4;
                        L.b(2131232060, wi6.M0(2131750309, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        x49Var = x49Var3;
                        savedStarGift = savedStarGift3;
                        u35Var = u35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (mraVar.c() && !x49Var.d && (!savedStarGift.unsaved || !savedStarGift.pinned_to_top)) {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = wi6.M0(2131749784, null);
                                i5 = 2131232427;
                            } else {
                                str = null;
                                M0 = wi6.M0(2131749989, null);
                                i5 = 2131232307;
                            }
                            x49 x49Var5 = x49Var;
                            int i13 = i5;
                            x49Var2 = x49Var5;
                            u35Var2 = u35Var;
                            L.b(i13, M0, new zz8(x49Var2, savedStarGift, u35Var2, view, (byte) 4), false);
                            L.l(2131232812, wi6.M0(2131749944, str), new n49(x49Var2, (byte) 0), savedStarGift.pinned_to_top);
                        } else {
                            x49Var2 = x49Var;
                            u35Var2 = u35Var;
                            str = null;
                            if (mraVar.c() && x49Var2.d) {
                                L.b(2131232812, wi6.M0(2131749944, null), new n49(x49Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = pk7.u1(i6).P2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (o6b.G1(i6, qi3.n(tL_starGiftUnique.owner_id))) {
                            if (o6b.I1(i6, tL_starGiftUnique)) {
                                i3 = 2131231914;
                                i4 = 2131749779;
                            } else {
                                i3 = 2131231936;
                                i4 = 2131749742;
                            }
                            L.b(i3, wi6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b) {
                                        case 0:
                                            x49 x49Var6 = x49Var2;
                                            w49 w49Var = new w49(x49Var6, x49Var6.getContext(), x49Var6.b, x49Var6.a.c, x49Var6.c, (byte) 0);
                                            w49Var.n2(savedStarGift5, null);
                                            w49Var.E2(false);
                                            return;
                                        case 1:
                                            x49 x49Var7 = x49Var2;
                                            w49 w49Var2 = new w49(x49Var7, x49Var7.getContext(), x49Var7.b, x49Var7.a.c, x49Var7.c, (byte) 1);
                                            w49Var2.n2(savedStarGift5, null);
                                            w49Var2.N1();
                                            return;
                                        default:
                                            x49 x49Var8 = x49Var2;
                                            w49 w49Var3 = new w49(x49Var8, x49Var8.getContext(), x49Var8.b, x49Var8.a.c, x49Var8.c, (byte) 2);
                                            w49Var3.n2(savedStarGift5, null);
                                            w49Var3.a2();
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
                        L.l(2131232218, wi6.M0(2131751718, str), new d09(x49Var2, str2, (byte) 12), z4);
                        if (str2 != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        L.l(2131232377, wi6.M0(2131745043, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        x49 x49Var6 = x49Var2;
                                        w49 w49Var = new w49(x49Var6, x49Var6.getContext(), x49Var6.b, x49Var6.a.c, x49Var6.c, (byte) 0);
                                        w49Var.n2(savedStarGift5, null);
                                        w49Var.E2(false);
                                        return;
                                    case 1:
                                        x49 x49Var7 = x49Var2;
                                        w49 w49Var2 = new w49(x49Var7, x49Var7.getContext(), x49Var7.b, x49Var7.a.c, x49Var7.c, (byte) 1);
                                        w49Var2.n2(savedStarGift5, null);
                                        w49Var2.N1();
                                        return;
                                    default:
                                        x49 x49Var8 = x49Var2;
                                        w49 w49Var3 = new w49(x49Var8, x49Var8.getContext(), x49Var8.b, x49Var8.a.c, x49Var8.c, (byte) 2);
                                        w49Var3.n2(savedStarGift5, null);
                                        w49Var3.a2();
                                        return;
                                }
                            }
                        }, z5);
                    } else {
                        x49Var2 = x49Var;
                        u35Var2 = u35Var;
                        str = null;
                        if (mraVar.c() && x49Var2.d) {
                            L.b(2131232812, wi6.M0(2131749944, null), new n49(x49Var2, (byte) 3), false);
                        }
                    }
                    if (o6b.G1(i6, mraVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = 2131232238;
                            i2 = 2131749881;
                        } else {
                            i = 2131231844;
                            i2 = 2131750099;
                        }
                        z = false;
                        L.b(i, wi6.M0(i2, str), new w38(x49Var2, savedStarGift, u35Var2, (byte) 26), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (qi3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == znc.h(i6).e()) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        L.l(2131231918, wi6.M0(2131749818, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b) {
                                    case 0:
                                        x49 x49Var6 = x49Var2;
                                        w49 w49Var = new w49(x49Var6, x49Var6.getContext(), x49Var6.b, x49Var6.a.c, x49Var6.c, (byte) 0);
                                        w49Var.n2(savedStarGift5, null);
                                        w49Var.E2(false);
                                        return;
                                    case 1:
                                        x49 x49Var7 = x49Var2;
                                        w49 w49Var2 = new w49(x49Var7, x49Var7.getContext(), x49Var7.b, x49Var7.a.c, x49Var7.c, (byte) 1);
                                        w49Var2.n2(savedStarGift5, null);
                                        w49Var2.N1();
                                        return;
                                    default:
                                        x49 x49Var8 = x49Var2;
                                        w49 w49Var3 = new w49(x49Var8, x49Var8.getContext(), x49Var8.b, x49Var8.a.c, x49Var8.c, (byte) 2);
                                        w49Var3.n2(savedStarGift5, null);
                                        w49Var3.a2();
                                        return;
                                }
                            }
                        }, z3);
                    }
                    if (q8bVar.h() && x49Var2.d) {
                        z2 = true;
                        L.b(2131232343, wi6.M0(2131749950, str), new w38(x49Var2, savedStarGift, L, (byte) 27), true);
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
                        u35Var2.E.getImageReceiver().u0(true);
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
        ykc ykcVar = (ykc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        x49 x49Var = this.a;
        mra mraVar = x49Var.a;
        int i = x49Var.b;
        if (x49Var.e != null) {
            Object obj3 = ykcVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (x49Var.h) {
                    if (!x49Var.d && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = savedStarGift.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && savedStarGift.unsaved) {
                            savedStarGift.unsaved = false;
                            TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                            tLMethod_payments_saveStarGift.stargift = x49Var.e.h(savedStarGift);
                            tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_saveStarGift, null, 64);
                        }
                        if (x49Var.e.r(savedStarGift, z2, true)) {
                            j41.b0(mraVar.a).Q(2131623982, 36, wi6.H(',', "GiftsPinLimit", pk7.u1(i).n4.Y1.f())).j();
                        }
                        if (!z) {
                            x49Var.f.B0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                o6b o6bVar = new o6b(x49Var.getContext(), x49Var.b, mraVar.c, x49Var.c, null);
                o6bVar.l3 = new n49(x49Var, (byte) 2);
                o6bVar.L2 = new if8(x49Var, savedStarGift, (byte) 17);
                o6bVar.n2(savedStarGift, x49Var.e);
                o6bVar.show();
            }
        }
    }
}
