package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;
public final class ly0 extends kc9 {
    public final byte c;
    public final Object d;

    public ly0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = od9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (od9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = od9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = od9Var.f;
                if (i2 != 1 && i2 != 2) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
            default:
                return true;
        }
    }

    public final s87 E(int i) {
        k1a k1aVar = (k1a) this.d;
        int i2 = k1aVar.w;
        if (i >= i2 && i < k1aVar.x) {
            return (s87) k1aVar.e.get(i - i2);
        }
        int i3 = k1aVar.E;
        if (i >= i3 && i < k1aVar.F) {
            return (s87) k1aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((p0b) this.d).J2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                if (((bh3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((mb4) obj).d.size();
            case 3:
                return ((lk4) obj).f3.size();
            case 4:
                return ((ca7) obj).c.size();
            case 5:
                return ((xu7) obj).h;
            case 6:
                return ((pq8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((k1a) obj).r;
            case 9:
                return ((z1a) obj).r.size();
            case 10:
                return ((p0b) obj).J2.length;
            case 11:
                return ((k6c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        vu7 vu7Var;
        switch (this.c) {
            case 5:
                xu7 xu7Var = (xu7) this.d;
                int i2 = xu7Var.E;
                if (i >= i2 && i < xu7Var.F) {
                    vu7Var = (vu7) xu7Var.b.get(i - i2);
                } else {
                    int i3 = xu7Var.n;
                    if (i >= i3 && i < xu7Var.r) {
                        vu7Var = (vu7) xu7Var.a.get(i - i3);
                    } else {
                        vu7Var = null;
                    }
                }
                if (vu7Var != null) {
                    return vu7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == xu7Var.y) {
                    return 2L;
                }
                if (i == xu7Var.s) {
                    return 3L;
                }
                if (i == xu7Var.w) {
                    return 4L;
                }
                if (i == xu7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((kb4) ((mb4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                xu7 xu7Var = (xu7) obj;
                if (i < xu7Var.E || i >= xu7Var.F) {
                    if (i == 0 || i == xu7Var.y) {
                        return 1;
                    }
                    if (i == xu7Var.s) {
                        return 2;
                    }
                    if (i == xu7Var.w || i == xu7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                pq8 pq8Var = (pq8) obj;
                if (i != pq8Var.X1) {
                    if (i >= pq8Var.Y1 && i < pq8Var.Z1) {
                        return pq8Var.V0();
                    }
                    if (i >= pq8Var.a2 && i < pq8Var.b2) {
                        return 1;
                    }
                    if (i == pq8Var.c2) {
                        return 2;
                    }
                    if (i == pq8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == pq8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 7:
                if (i == 0 || i == 6) {
                    return 0;
                }
                if (i == 7) {
                    return 1;
                }
                if (i == 5 || i == 8) {
                    return 3;
                }
                return 2;
            case 8:
                k1a k1aVar = (k1a) obj;
                if (i == k1aVar.s || i == k1aVar.y) {
                    return 0;
                }
                s87 E = E(i);
                if (E != null && E.I3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String M0;
        String M02;
        String M03;
        boolean z4;
        int e1;
        boolean z5;
        int e12;
        boolean z6;
        String M04;
        String M05;
        boolean z7;
        x1a x1aVar;
        a03 a03Var;
        int i2;
        float f = 0.0f;
        vu7 vu7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                mb4 mb4Var = (mb4) this.d;
                ArrayList arrayList = mb4Var.d;
                if (((kb4) arrayList.get(i)).a == 1) {
                    lb4 lb4Var = (lb4) od9Var.a;
                    lb4Var.c.setColorFilter(new PorterDuffColorFilter(mb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    lb4Var.c.setImageDrawable(mb4Var.getContext().getDrawable(((kb4) arrayList.get(i)).b));
                    lb4Var.a.setText(((kb4) arrayList.get(i)).c);
                    lb4Var.b.setText(((kb4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((kk4) od9Var).v.setData((jk4) ((lk4) this.d).f3.get(i));
                return;
            case 4:
                ca7 ca7Var = (ca7) this.d;
                ((ba7) od9Var.a).a((TLObject) ca7Var.c.get(i), ((Integer) ca7Var.b.get(i)).intValue(), false);
                return;
            case 5:
                xu7 xu7Var = (xu7) this.d;
                rtb rtbVar = xu7Var.f;
                int i3 = od9Var.f;
                View view = od9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            c43 c43Var = (c43) view;
                            Drawable drawable = c43Var.getContext().getResources().getDrawable(2131232579);
                            Drawable drawable2 = c43Var.getContext().getResources().getDrawable(2131232580);
                            int i4 = wtb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            uub.x(c43Var, drawable, i4, rtbVar, mode);
                            uub.x(c43Var, drawable2, wtb.k7, rtbVar, mode);
                            po2 po2Var = new po2(drawable, drawable2);
                            c43Var.a.l(of6.M0(2131743444, null), false);
                            c43Var.b.setImageDrawable(po2Var);
                            c43Var.c = false;
                            return;
                        }
                        return;
                    }
                    fj5 fj5Var = (fj5) view;
                    if (i == 0) {
                        fj5Var.setText(of6.M0(2131743850, null));
                        return;
                    } else if (i == xu7Var.y) {
                        fj5Var.setText(of6.M0(2131743928, null));
                        return;
                    } else {
                        return;
                    }
                }
                wu7 wu7Var = (wu7) view;
                int i5 = xu7Var.E;
                if (i >= i5 && i < xu7Var.F) {
                    vu7Var = (vu7) xu7Var.b.get(i - i5);
                }
                int i6 = xu7Var.n;
                if (i >= i6 && i < xu7Var.r) {
                    vu7Var = (vu7) xu7Var.a.get(i - i6);
                }
                if (vu7Var != null) {
                    if (wu7Var.e == vu7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (vu7Var == xu7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (xu7Var.J.get(vu7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    wu7Var.e = vu7Var;
                    wu7Var.a.setText(vu7Var.f);
                    if (i == xu7Var.F - 1) {
                        z8 = false;
                    }
                    wu7Var.d = z8;
                    wu7Var.b.a(z2, z);
                    wu7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = od9Var.a;
                pq8 pq8Var = (pq8) this.d;
                int i7 = pq8Var.a2;
                if (i >= i7 && i < pq8Var.b2) {
                    dq8 dq8Var = (dq8) view2;
                    yq8 yq8Var = (yq8) pq8Var.O1.get(i - i7);
                    if (i == pq8Var.b2 - 1) {
                        z8 = false;
                    }
                    dq8Var.a(yq8Var, z8);
                    return;
                } else if (i >= pq8Var.Y1 && i < pq8Var.Z1) {
                    pq8Var.W0(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = od9Var.f;
                if (i8 == 0) {
                    fj5 fj5Var2 = (fj5) od9Var.a;
                    if (i == 0) {
                        M03 = of6.M0(2131745702, null);
                    } else {
                        M03 = of6.M0(2131745706, null);
                    }
                    fj5Var2.setText(M03);
                    return;
                }
                View view3 = od9Var.a;
                if (i8 == 1) {
                    String M06 = of6.M0(2131745705, null);
                    fn0 fn0Var = kod.h;
                    fn0Var.a();
                    ((tqb) view3).f(M06, fn0Var.d, false);
                    return;
                } else if (i8 == 2) {
                    nsb nsbVar = (nsb) view3;
                    if (i == 1) {
                        nsbVar.c(of6.M0(2131745700, null), cn9.l(new StringBuilder(), ((qu9) kod.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = of6.M0(2131745710, null);
                        mu9 mu9Var = (mu9) kod.e.a();
                        if (mu9Var == mu9.a) {
                            M02 = of6.M0(2131745709, null);
                        } else if (mu9Var == mu9.b) {
                            M02 = of6.M0(2131745707, null);
                        } else {
                            M02 = of6.M0(2131745708, null);
                        }
                        nsbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        nsbVar.c(of6.M0(2131745703, null), cn9.l(new StringBuilder(), ((nu9) kod.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        nsbVar.c(of6.M0(2131745711, null), tu9.b0(kod.g.a()), false, false);
                        return;
                    }
                } else {
                    frb frbVar = (frb) view3;
                    if (i == 5) {
                        M0 = of6.M0(2131745701, null);
                    } else {
                        M0 = of6.M0(2131745704, null);
                    }
                    frbVar.setText(M0);
                    return;
                }
            case 8:
                k1a k1aVar = (k1a) this.d;
                lj4 lj4Var = k1aVar.K;
                int i9 = od9Var.f;
                View view4 = od9Var.a;
                if (i9 == 0) {
                    g95 g95Var = (g95) view4;
                    if (i == k1aVar.s) {
                        String M08 = of6.M0(2131751301, null);
                        boolean equals = g95Var.getText().equals(M08);
                        boolean z9 = k1aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = of6.M0(2131747147, null);
                            } else {
                                M05 = of6.M0(2131745767, null);
                            }
                            boolean z10 = k1aVar.I;
                            zi ziVar = g95Var.b;
                            ziVar.c(M05, true, z10);
                            ziVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = of6.M0(2131747147, null);
                        } else {
                            M04 = of6.M0(2131745767, null);
                        }
                        g95Var.b(M08, M04, new j1a(this));
                        return;
                    } else if (i == k1aVar.y) {
                        g95Var.b(of6.M0(2131746076, null), of6.M0(2131745210, null), new ws8(this, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                s87 E = E(i);
                if (E != null) {
                    if (k1aVar.J.x0() && i >= k1aVar.w && i < k1aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        h1a h1aVar = (h1a) view4;
                        uub.h(wtb.d6, null, h1aVar);
                        nka nkaVar = h1aVar.a;
                        if (nkaVar.getMessage() == null) {
                            e12 = 0;
                        } else {
                            e12 = nkaVar.getMessage().e1();
                        }
                        nkaVar.c(E, true);
                        int e13 = nkaVar.getMessage().e1();
                        lj4Var.a = s87.B0(nkaVar.getMessage().k);
                        lj4Var.b = e13;
                        boolean f2 = k1aVar.J.f(lj4Var);
                        if (e12 == E.e1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        nkaVar.b(f2, z6);
                        if (e12 != E.e1()) {
                            z8 = false;
                        }
                        if (nkaVar.P != z4) {
                            nkaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                nkaVar.Q = f;
                            }
                            nkaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        jka jkaVar = (jka) view4;
                        if (jkaVar.getMessage() == null) {
                            e1 = 0;
                        } else {
                            e1 = jkaVar.getMessage().e1();
                        }
                        jkaVar.f(E, true);
                        int e14 = jkaVar.getMessage().e1();
                        lj4Var.a = s87.B0(jkaVar.getMessage().k);
                        lj4Var.b = e14;
                        boolean f3 = k1aVar.J.f(lj4Var);
                        if (e1 == E.e1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        jkaVar.e(f3, z5);
                        if (e1 != E.e1()) {
                            z8 = false;
                        }
                        if (jkaVar.e0 != z4) {
                            jkaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                jkaVar.f0 = f;
                            }
                            jkaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = od9Var.a;
                z1a z1aVar = (z1a) this.d;
                ArrayList arrayList2 = z1aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    w1a w1aVar = (w1a) arrayList2.get(i);
                    y1a y1aVar = (y1a) view5;
                    ea9 ea9Var = y1aVar.d;
                    if (ea9Var != null && ea9Var.equals(w1aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = w1aVar.a.g();
                        tL_reactionCount.count = w1aVar.b;
                        z1a z1aVar2 = y1aVar.s;
                        x1a x1aVar2 = new x1a(y1aVar, z1aVar2.a, y1aVar, tL_reactionCount, z1aVar2.c);
                        y1aVar.a = x1aVar2;
                        x1aVar2.E.d(ol.M(29.0f), ol.M(100.0f));
                        x1aVar = y1aVar.a;
                        x1aVar.p = true;
                        x1aVar.R = true;
                    } else {
                        x1aVar = y1aVar.a;
                        x1aVar.v = w1aVar.b;
                    }
                    y1aVar.d = w1aVar.a;
                    if (!z7) {
                        x1aVar.e = x1aVar.z;
                    }
                    x1aVar.z = ol.M(44.33f);
                    y1aVar.a.t = !TextUtils.isEmpty(w1aVar.c);
                    x1a x1aVar3 = y1aVar.a;
                    boolean z11 = x1aVar3.t;
                    tn tnVar = x1aVar3.F;
                    if (z11) {
                        tnVar.t(sx3.m(w1aVar.c, tnVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (tnVar != null) {
                        tnVar.t("", !z7, true);
                    }
                    y1aVar.a.getClass();
                    y1aVar.a.E.c(w1aVar.b, !z7);
                    x1a x1aVar4 = y1aVar.a;
                    if (x1aVar4.E != null && (x1aVar4.v > 0 || x1aVar4.t)) {
                        float f4 = x1aVar4.z;
                        int ceil = (int) Math.ceil(a03Var.m);
                        if (y1aVar.a.t) {
                            f = 4.0f;
                        }
                        x1a x1aVar5 = y1aVar.a;
                        x1aVar4.z = (int) (ol.M(f) + ceil + x1aVar5.F.d + f4);
                        x1aVar4 = x1aVar5;
                    }
                    if (z7) {
                        x1aVar4.e = x1aVar4.z;
                    }
                    x1aVar4.A = ol.M(28.0f);
                    x1a x1aVar6 = y1aVar.a;
                    x1aVar6.o = y1aVar.e;
                    if (y1aVar.r) {
                        x1aVar6.a();
                    }
                    if (!z7) {
                        y1aVar.requestLayout();
                    }
                    y1a y1aVar2 = (y1a) view5;
                    if (w1aVar.a.h != z1aVar.h) {
                        z8 = false;
                    }
                    y1aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((p0b) this.d).J2;
                my0 my0Var = (my0) od9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (my0Var.a != i10) {
                    my0Var.a = i10;
                    my0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                i6c i6cVar = (i6c) od9Var.a;
                h6c h6cVar = (h6c) ((k6c) this.d).U.get(i);
                k6c k6cVar = i6cVar.s;
                af0 af0Var = i6cVar.a;
                h6c h6cVar2 = i6cVar.e;
                if (h6cVar2 == null || h6cVar2.a != h6cVar.a || !Objects.equals(h6cVar2.b, h6cVar.b)) {
                    z8 = false;
                }
                if (k6cVar.a0 >= 1.0f && k6cVar.k0 == null) {
                    i6cVar.setScaleX(1.0f);
                    i6cVar.setScaleY(1.0f);
                    i6cVar.setAlpha(1.0f);
                }
                i6cVar.e = h6cVar;
                if (!z8) {
                    af0Var.setAnimatedEmojiDrawable(null);
                    i6cVar.h = null;
                    i6cVar.n = 0;
                    if (h6cVar.a != 0) {
                        i6cVar.f = null;
                        af0Var.setVisibility(0);
                        dm dmVar = new dm(3, k6cVar.a, h6cVar.a);
                        i6cVar.h = dmVar;
                        af0Var.setAnimatedEmojiDrawable(dmVar);
                    } else {
                        if (h6cVar.b.booleanValue()) {
                            i2 = 2131743632;
                        } else {
                            i2 = 2131743631;
                        }
                        i6cVar.f = of6.M0(i2, null);
                        af0Var.setVisibility(8);
                    }
                    i6cVar.setContentDescription(i6cVar.f);
                }
                i6cVar.a(z8);
                i6cVar.requestLayout();
                i6cVar.invalidate();
                return;
            default:
                ((m2d) od9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        fj5 fj5Var;
        int intValue;
        int i8;
        oq8 oq8Var;
        nsb nsbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new od9(((ny0) obj).O1);
            case 1:
                bh3 bh3Var = (bh3) obj;
                if (i == 0) {
                    linearLayout = bh3Var.U1;
                } else if (i == 2) {
                    View view2 = bh3Var.V1;
                    ad9 ad9Var = new ad9(-1, -2);
                    int i11 = bh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) ad9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) ad9Var).rightMargin = i11;
                    view2.setLayoutParams(ad9Var);
                    linearLayout = view2;
                } else {
                    frb frbVar = new frb(viewGroup.getContext());
                    frbVar.setFixedSize(12);
                    int i12 = wtb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(wtb.w0(null, i12, false));
                    uub.x(frbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    po2 po2Var = new po2(colorDrawable, wtb.W0(viewGroup.getContext(), 2131231236, wtb.b7));
                    po2Var.x = true;
                    frbVar.setBackgroundDrawable(po2Var);
                    linearLayout = frbVar;
                }
                return new od9(linearLayout);
            case 2:
                mb4 mb4Var = (mb4) obj;
                rtb rtbVar = mb4Var.a;
                if (i == 0) {
                    view = new jb4(mb4Var, mb4Var.getContext());
                } else if (i == 2) {
                    view = new sm4(mb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = mb4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, sye.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(ol.o());
                    uub.X(textView, wtb.G6, rtbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, sye.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    uub.X(textView2, wtb.y6, rtbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, sye.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return my6.h(view, view, -1, -2);
            case 3:
                ik4 ik4Var = new ik4(viewGroup.getContext(), ((lk4) obj).o2);
                ?? od9Var = new od9(ik4Var);
                od9Var.v = ik4Var;
                ik4Var.setLayoutParams(new ad9(-2, ol.M(30.0f)));
                return od9Var;
            case 4:
                ba7 ba7Var = new ba7(viewGroup.getContext());
                ba7Var.setLayoutParams(new ad9(-1, ol.M(50.0f)));
                return new od9(ba7Var);
            case 5:
                rtb rtbVar2 = ((xu7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            fj5 fj5Var2 = new fj5(context2, rtbVar2);
                            uub.h(wtb.d6, rtbVar2, fj5Var2);
                            fj5Var = fj5Var2;
                        } else {
                            fj5Var = new eia(context2, (cn9) null);
                        }
                    } else {
                        c43 c43Var = new c43(70, rtbVar2, context2);
                        c43Var.d = (byte) 61;
                        uub.h(wtb.d6, rtbVar2, c43Var);
                        fj5Var = c43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(ol.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, rtbVar2);
                    boolean z = of6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    int i14 = i2 | 16;
                    if (z) {
                        i3 = 0;
                    } else {
                        i3 = 20;
                    }
                    float f = i3;
                    if (!z) {
                        i9 = 0;
                    }
                    frameLayout3.addView(radioButton, sye.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    di2 di2Var = new di2(24, rtbVar2, context2);
                    frameLayout3.c = di2Var;
                    int i15 = wtb.d6;
                    di2Var.b(-1, i15, wtb.k7);
                    di2Var.setDrawUnchecked(false);
                    di2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = of6.a0;
                    if (z2) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i16 = i4 | 16;
                    int i17 = 18;
                    if (z2) {
                        i5 = 0;
                    } else {
                        i5 = 18;
                    }
                    float f2 = i5;
                    if (!z2) {
                        i17 = 0;
                    }
                    frameLayout3.addView(di2Var, sye.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    di2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    uub.X(textView3, wtb.G6, rtbVar2);
                    np8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (of6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = of6.a0;
                    if (z3) {
                        i10 = 5;
                    }
                    int i18 = i10 | 16;
                    if (z3) {
                        i7 = 23;
                    } else {
                        i7 = 61;
                    }
                    float f3 = i7;
                    if (!z3) {
                        i13 = 23;
                    }
                    frameLayout3.addView(textView3, sye.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    uub.h(i15, rtbVar2, frameLayout3);
                    fj5Var = frameLayout3;
                }
                return my6.h(fj5Var, fj5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                pq8 pq8Var = (pq8) obj;
                View X0 = pq8Var.X0(context3, i);
                if (X0 != null) {
                    return my6.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    oq8Var = new oq8(this, context3, pq8Var.H0);
                                } else {
                                    erb erbVar = new erb(context3, pq8Var.H0);
                                    erbVar.setBackground(true);
                                    String M0 = of6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = wtb.Xc;
                                    erbVar.setText(ol.H2(ol.O2(M0, i19, 0, new Runnable(this) {
                                        public final ly0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ly0 ly0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    k11.u(((pq8) ly0Var.d).k2.getParentActivity(), of6.M0(2131743835, null));
                                                    return;
                                                default:
                                                    k11.u(((pq8) ly0Var.d).k2.getParentActivity(), of6.M0(2131746497, null));
                                                    return;
                                            }
                                        }
                                    }, null), ol.O2(of6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final ly0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ly0 ly0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    k11.u(((pq8) ly0Var.d).k2.getParentActivity(), of6.M0(2131743835, null));
                                                    return;
                                                default:
                                                    k11.u(((pq8) ly0Var.d).k2.getParentActivity(), of6.M0(2131746497, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    oq8Var = erbVar;
                                }
                            } else {
                                oq8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            oq8Var = new h82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = wtb.a7;
                        eia eiaVar = new eia(context3, wtb.v0(i20, pq8Var.H0), 0);
                        uub.h(i20, pq8Var.H0, eiaVar);
                        oq8Var = eiaVar;
                    }
                } else {
                    kub kubVar = new kub((byte) 10, context3, this);
                    pq8Var.j2 = kubVar;
                    kubVar.setOrientation(1);
                    View view3 = pq8Var.s2;
                    if (view3 == null) {
                        pq8Var.i2 = new ib4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = wtb.Dk;
                        canvas.drawColor(lo2.f(0.5f, wtb.v0(i21, pq8Var.H0), wtb.v0(wtb.h5, pq8Var.H0)));
                        pq8Var.i2.setBackgroundBitmap(createBitmap);
                        pv4 pv4Var = pq8Var.i2.b;
                        pv4Var.z = i21;
                        pv4Var.A = wtb.Ck;
                        pv4Var.b();
                        kubVar.addView(pq8Var.i2, sye.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) pq8Var.s2.getParent()).removeView(pq8Var.s2);
                        }
                        pq8Var.U0(kubVar);
                    }
                    if (pq8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        pq8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = pq8Var.l2;
                        if (num == null) {
                            intValue = wtb.v0(wtb.v6, pq8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        pq8Var.F2 = new ma6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            pq8Var.F2[i22] = new z21(context3, pq8Var.H0, (byte) 5);
                            ma6 ma6Var = pq8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            ma6Var.setVisibility(i8);
                            pq8Var.F2[i22].setTextSize(1, 16.0f);
                            pq8Var.F2[i22].setTypeface(ol.o());
                            pq8Var.F2[i22].setGravity(1);
                            uub.X(pq8Var.F2[i22], wtb.G6, pq8Var.H0);
                            uub.G(pq8Var.F2[i22], wtb.J6, pq8Var.H0);
                            pq8Var.E2.addView(pq8Var.F2[i22], sye.c(-2.0f, -1));
                        }
                    }
                    if (pq8Var.E2.getParent() != null) {
                        ((ViewGroup) pq8Var.E2.getParent()).removeView(pq8Var.E2);
                    }
                    kubVar.addView(pq8Var.E2, sye.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (pq8Var.G2 == null) {
                        ma6 ma6Var2 = new ma6(pq8Var.getContext(), pq8Var.H0);
                        pq8Var.G2 = ma6Var2;
                        ma6Var2.setTextSize(1, 14.0f);
                        pq8Var.G2.setGravity(1);
                        uub.X(pq8Var.G2, wtb.G6, pq8Var.H0);
                        uub.G(pq8Var.G2, wtb.J6, pq8Var.H0);
                    }
                    if (pq8Var.G2.getParent() != null) {
                        ((ViewGroup) pq8Var.G2.getParent()).removeView(pq8Var.G2);
                    }
                    kubVar.addView(pq8Var.G2, sye.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    pq8Var.Z0(false);
                    pq8Var.h2 = new vb(context3, (byte) 5);
                    z56 z56Var = new z56((byte) 14, context3, this);
                    z56Var.setClipChildren(false);
                    z56Var.addView(pq8Var.h2);
                    z56Var.addView(kubVar);
                    ib4 ib4Var = pq8Var.i2;
                    oq8Var = z56Var;
                    if (ib4Var != null) {
                        ib4Var.setStarParticlesView(pq8Var.h2);
                        oq8Var = z56Var;
                    }
                }
                oq8Var.setLayoutParams(new ad9(-1, -2));
                pq8Var.T0(i, oq8Var);
                return new od9(oq8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    nsbVar = new fj5(context4);
                } else if (i == 1) {
                    nsbVar = new tqb(context4);
                } else if (i == 2) {
                    nsb nsbVar2 = new nsb(context4);
                    nsbVar2.setCanDisable(true);
                    nsbVar = nsbVar2;
                } else {
                    nsbVar = new frb(context4);
                }
                nsbVar.setLayoutParams(new ad9(-1, -2));
                return new od9(nsbVar);
            case 8:
                if (i == 0) {
                    frameLayout = new g95(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    nka nkaVar = new nka(2, null, context5);
                    frameLayout5.a = nkaVar;
                    nkaVar.r.setVisibility(8);
                    frameLayout5.addView(nkaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new jka(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new ad9(-1, -2));
                return new od9(frameLayout);
            case 9:
                z1a z1aVar = (z1a) obj;
                return new od9(new y1a(z1aVar, z1aVar.getContext()));
            case 10:
                ?? view4 = new View(((p0b) obj).getContext());
                view4.a = 0;
                return new od9(view4);
            case 11:
                i6c i6cVar = new i6c((k6c) obj, viewGroup.getContext());
                i6cVar.setLayoutParams(new ad9(-2, -1));
                return new od9(i6cVar);
            default:
                r2d r2dVar = (r2d) obj;
                return new od9(new m2d(r2dVar.F, r2dVar.c));
        }
    }

    @Override
    public final void y(od9 od9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                z1a z1aVar = (z1a) this.d;
                ArrayList arrayList = z1aVar.r;
                int b = od9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    y1a y1aVar = (y1a) od9Var.a;
                    if (((w1a) arrayList.get(b)).a.h == z1aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y1aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ly0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(od9 od9Var, int i) {
    }

    private final void G(od9 od9Var, int i) {
    }
}
