package defpackage;

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class b49 implements sbf, tbf {
    public final i49 a;

    public b49(i49 i49Var) {
        this.a = i49Var;
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        i49 i49Var;
        voc vocVar;
        q45 q45Var;
        final i49 i49Var2;
        final voc vocVar2;
        q45 q45Var2;
        ?? r9;
        String str;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        String str2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        String M0;
        int i5;
        q45 q45Var3;
        int i6;
        boolean z6;
        voc vocVar3;
        i49 i49Var3 = this.a;
        int i7 = i49Var3.b;
        eqa eqaVar = i49Var3.a;
        boolean z7 = false;
        if (i49Var3.e != null) {
            if (view instanceof q45) {
                Object obj = v6fVar.H;
                if (obj instanceof voc) {
                    q45 q45Var4 = (q45) view;
                    voc vocVar4 = (voc) obj;
                    e eVar = eqaVar.a;
                    x6b x6bVar = eqaVar.e;
                    ?? L = h16.L(eVar, view);
                    eqaVar.N = L;
                    if (x6bVar.h()) {
                        if (!i49Var3.d) {
                            x6bVar.d().size();
                        }
                        ?? M = L.M();
                        M.b(2131231249, fj6.M0(2131753710, null), new hp1(L, (byte) 3), false);
                        M.k();
                        cm3 cm3Var = new cm3(i49Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(i49Var3.getContext());
                        cm3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z8 = true;
                        M.r(cm3Var, euh.o(-1, -2));
                        if (x6bVar.d().size() + 1 < mk7.w1(i7).r4.G.f()) {
                            a8 a8Var = new a8(0, i49Var3.c, i49Var3.getContext(), false, false);
                            a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                            int i8 = yle.y8;
                            a8Var.c(i8, yle.z8);
                            a8Var.i(0.12f, i8);
                            a8Var.k(fj6.M0(2131749976, null), 2131231838, null);
                            a8Var.setOnClickListener(new l35(i49Var3, L, vocVar4, (byte) 17));
                            linearLayout.addView(a8Var, euh.o(-1, -2));
                        }
                        ArrayList d = x6bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            atc atcVar = (atc) d.get(i9);
                            ?? r11 = x6bVar.e(atcVar.collection_id).l;
                            int size2 = r11.size();
                            int i11 = z7;
                            while (true) {
                                if (i11 < size2) {
                                    Object obj2 = r11.get(i11);
                                    int i12 = i11 + 1;
                                    q45Var3 = q45Var4;
                                    if (h7b.h((voc) obj2, vocVar4)) {
                                        i6 = size;
                                        z6 = z8;
                                        break;
                                    }
                                    q45Var4 = q45Var3;
                                    i11 = i12;
                                } else {
                                    q45Var3 = q45Var4;
                                    i6 = size;
                                    z6 = false;
                                    break;
                                }
                            }
                            a8 a8Var2 = new a8(2, i49Var3.c, i49Var3.getContext(), false, false);
                            a8Var2.setChecked(z6);
                            i49 i49Var4 = i49Var3;
                            a8Var2.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                            int i13 = yle.y8;
                            a8Var2.c(i13, yle.z8);
                            a8Var2.i(0.12f, i13);
                            if (atcVar.icon != null) {
                                cn cnVar = new cn(3, i7, atcVar.icon);
                                ImageView imageView = a8Var2.getImageView();
                                vocVar3 = vocVar4;
                                imageView.addOnAttachStateChangeListener(new ge(cnVar, z8 ? (byte) 1 : (byte) 0));
                                a8Var2.k(atcVar.title, 0, cnVar);
                            } else {
                                vocVar3 = vocVar4;
                                a8Var2.k(atcVar.title, 2131232171, null);
                            }
                            ArrayList arrayList = d;
                            int i14 = i6;
                            LinearLayout linearLayout2 = linearLayout;
                            voc vocVar5 = vocVar3;
                            a8Var2.setOnClickListener(new pc7(i49Var4, z6, atcVar, vocVar5, L, (byte) 1));
                            linearLayout2.addView(a8Var2, euh.o(-1, -2));
                            i49Var3 = i49Var4;
                            vocVar4 = vocVar5;
                            d = arrayList;
                            i9 = i10;
                            size = i14;
                            z8 = true;
                            z7 = false;
                            linearLayout = linearLayout2;
                            q45Var4 = q45Var3;
                        }
                        i49Var = i49Var3;
                        vocVar = vocVar4;
                        q45Var = q45Var4;
                        L.b(2131232061, fj6.M0(2131750275, null), new d30(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        i49Var = i49Var3;
                        vocVar = vocVar4;
                        q45Var = q45Var4;
                    }
                    if (vocVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (eqaVar.c() && !i49Var.d && (!vocVar.unsaved || !vocVar.pinned_to_top)) {
                            if (vocVar.pinned_to_top) {
                                str = null;
                                M0 = fj6.M0(2131749750, null);
                                i5 = 2131232428;
                            } else {
                                str = null;
                                M0 = fj6.M0(2131749955, null);
                                i5 = 2131232308;
                            }
                            i49 i49Var5 = i49Var;
                            int i15 = i5;
                            i49Var2 = i49Var5;
                            vocVar2 = vocVar;
                            q45Var2 = q45Var;
                            z3 = true;
                            L.b(i15, M0, new pz8(i49Var2, vocVar2, q45Var2, view, (byte) 6), false);
                            L.l(2131232813, fj6.M0(2131749910, str), new y39(i49Var2, (byte) 0), vocVar2.pinned_to_top);
                        } else {
                            i49Var2 = i49Var;
                            vocVar2 = vocVar;
                            q45Var2 = q45Var;
                            z3 = true;
                            z3 = true;
                            z3 = true;
                            str = null;
                            if (eqaVar.c() && i49Var2.d) {
                                L.b(2131232813, fj6.M0(2131749910, null), new y39(i49Var2, (byte) 1), false);
                            }
                        }
                        TL_stars.StarGift starGift = vocVar2.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = mk7.w1(i7).S2 + "/nft/" + vocVar2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (v4b.G1(i7, gj3.n(tL_starGiftUnique.owner_id))) {
                            if (v4b.I1(i7, tL_starGiftUnique)) {
                                i3 = 2131231915;
                                i4 = 2131749745;
                            } else {
                                i3 = 2131231937;
                                i4 = 2131749708;
                            }
                            L.b(i3, fj6.M0(i4, str), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r3;
                                    voc vocVar6 = vocVar2;
                                    switch (b) {
                                        case 0:
                                            i49 i49Var6 = i49Var2;
                                            h49 h49Var = new h49(i49Var6, i49Var6.getContext(), i49Var6.b, i49Var6.a.c, i49Var6.c, (byte) 0);
                                            h49Var.m2(vocVar6, null);
                                            h49Var.E2(false);
                                            return;
                                        case 1:
                                            i49 i49Var7 = i49Var2;
                                            h49 h49Var2 = new h49(i49Var7, i49Var7.getContext(), i49Var7.b, i49Var7.a.c, i49Var7.c, (byte) 1);
                                            h49Var2.m2(vocVar6, null);
                                            h49Var2.N1();
                                            return;
                                        default:
                                            i49 i49Var8 = i49Var2;
                                            h49 h49Var3 = new h49(i49Var8, i49Var8.getContext(), i49Var8.b, i49Var8.a.c, i49Var8.c, (byte) 2);
                                            h49Var3.m2(vocVar6, null);
                                            h49Var3.a2();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (str2 != null) {
                            z4 = z3 ? 1 : 0;
                        } else {
                            z4 = false;
                        }
                        L.l(2131232219, fj6.M0(2131751685, str), new zw8(i49Var2, str2, (byte) 26), z4);
                        if (str2 != null) {
                            z5 = z3 ? 1 : 0;
                        } else {
                            z5 = false;
                        }
                        String M02 = fj6.M0(2131744982, str);
                        final byte b = z3 ? (byte) 1 : (byte) 0;
                        L.l(2131232378, M02, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                voc vocVar6 = vocVar2;
                                switch (b2) {
                                    case 0:
                                        i49 i49Var6 = i49Var2;
                                        h49 h49Var = new h49(i49Var6, i49Var6.getContext(), i49Var6.b, i49Var6.a.c, i49Var6.c, (byte) 0);
                                        h49Var.m2(vocVar6, null);
                                        h49Var.E2(false);
                                        return;
                                    case 1:
                                        i49 i49Var7 = i49Var2;
                                        h49 h49Var2 = new h49(i49Var7, i49Var7.getContext(), i49Var7.b, i49Var7.a.c, i49Var7.c, (byte) 1);
                                        h49Var2.m2(vocVar6, null);
                                        h49Var2.N1();
                                        return;
                                    default:
                                        i49 i49Var8 = i49Var2;
                                        h49 h49Var3 = new h49(i49Var8, i49Var8.getContext(), i49Var8.b, i49Var8.a.c, i49Var8.c, (byte) 2);
                                        h49Var3.m2(vocVar6, null);
                                        h49Var3.a2();
                                        return;
                                }
                            }
                        }, z5);
                        r9 = z3;
                    } else {
                        i49Var2 = i49Var;
                        vocVar2 = vocVar;
                        q45Var2 = q45Var;
                        r9 = 1;
                        r9 = 1;
                        r9 = 1;
                        str = null;
                        if (eqaVar.c() && i49Var2.d) {
                            L.b(2131232813, fj6.M0(2131749910, null), new y39(i49Var2, (byte) 3), false);
                        }
                    }
                    if (v4b.G1(i7, eqaVar.c)) {
                        if (vocVar2.unsaved) {
                            i = 2131232239;
                            i2 = 2131749847;
                        } else {
                            i = 2131231845;
                            i2 = 2131750065;
                        }
                        z = false;
                        L.b(i, fj6.M0(i2, str), new e49(i49Var2, vocVar2, q45Var2, (byte) 0), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = vocVar2.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        if (gj3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == t9f.h(i7).e()) {
                            z2 = r9;
                        } else {
                            z2 = z;
                        }
                        L.l(2131231919, fj6.M0(2131749784, str), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = b;
                                voc vocVar6 = vocVar2;
                                switch (b2) {
                                    case 0:
                                        i49 i49Var6 = i49Var2;
                                        h49 h49Var = new h49(i49Var6, i49Var6.getContext(), i49Var6.b, i49Var6.a.c, i49Var6.c, (byte) 0);
                                        h49Var.m2(vocVar6, null);
                                        h49Var.E2(false);
                                        return;
                                    case 1:
                                        i49 i49Var7 = i49Var2;
                                        h49 h49Var2 = new h49(i49Var7, i49Var7.getContext(), i49Var7.b, i49Var7.a.c, i49Var7.c, (byte) 1);
                                        h49Var2.m2(vocVar6, null);
                                        h49Var2.N1();
                                        return;
                                    default:
                                        i49 i49Var8 = i49Var2;
                                        h49 h49Var3 = new h49(i49Var8, i49Var8.getContext(), i49Var8.b, i49Var8.a.c, i49Var8.c, (byte) 2);
                                        h49Var3.m2(vocVar6, null);
                                        h49Var3.a2();
                                        return;
                                }
                            }
                        }, z2);
                    }
                    if (x6bVar.h() && i49Var2.d) {
                        L.b(2131232344, fj6.M0(2131749916, str), new e49(i49Var2, vocVar2, L, r9), r9);
                        L.H();
                        L.u();
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = r9;
                        L.v = r9;
                        L.S = r9;
                        Point point = nm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - nm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = r9;
                        L.o0 = r9;
                        L.c0();
                        q45Var2.H.getImageReceiver().u0(r9);
                        z7 = r9;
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
        v6f v6fVar = (v6f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        i49 i49Var = this.a;
        eqa eqaVar = i49Var.a;
        int i = i49Var.b;
        if (i49Var.e != null) {
            Object obj3 = v6fVar.H;
            if (obj3 instanceof voc) {
                voc vocVar = (voc) obj3;
                if (i49Var.h) {
                    if (!i49Var.d && (vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                        boolean z = vocVar.pinned_to_top;
                        boolean z2 = !z;
                        if (!z && vocVar.unsaved) {
                            vocVar.unsaved = false;
                            ?? tLMethod = new TLMethod();
                            tLMethod.stargift = i49Var.e.h(vocVar);
                            tLMethod.unsave = vocVar.unsaved;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod, null, 64);
                        }
                        if (i49Var.e.r(vocVar, z2, true)) {
                            v41.b0(eqaVar.a).Q(2131623982, 36, fj6.H(',', "GiftsPinLimit", mk7.w1(i).r4.b2.f())).j();
                        }
                        if (!z) {
                            i49Var.f.B0(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                v4b v4bVar = new v4b(i49Var.getContext(), i49Var.b, eqaVar.c, i49Var.c, null);
                v4bVar.o3 = new y39(i49Var, (byte) 2);
                v4bVar.O2 = new ve8(i49Var, vocVar, (byte) 20);
                v4bVar.m2(vocVar, i49Var.e);
                v4bVar.show();
            }
        }
    }
}
