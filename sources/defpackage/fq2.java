package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LanguageSelectActivity;
public final class fq2 extends sh9 {
    public final byte a;
    public final Object b;

    public fq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        View view;
        View view2;
        View m;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                sq2 sq2Var = (sq2) obj;
                if (i == 0) {
                    sq2Var.e = !sq2Var.d.canScrollVertically(-1);
                    sq2Var.d.canScrollVertically(1);
                    return;
                }
                return;
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 12:
            case 13:
            case 14:
            case 15:
            case 23:
            case 25:
            case 27:
            default:
                return;
            case 4:
                if (i == 1) {
                    nm.x1(((h03) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                l04 l04Var = (l04) obj;
                if (i == 0 && l04Var.n >= 0.0f && !l04Var.b.canScrollVertically(-1)) {
                    l04Var.n = -1.0f;
                    return;
                }
                return;
            case 11:
                h24 h24Var = (h24) obj;
                if (i == 1) {
                    z2 = true;
                }
                h24Var.g0 = z2;
                if (i != 0) {
                    h24Var.e0 = System.currentTimeMillis() - h24.j0;
                }
                h24Var.invalidate();
                return;
            case 16:
                if (i == 0) {
                    a45 a45Var = (a45) obj;
                    if (a45Var.l2) {
                        a45Var.l2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((d65) obj).g++;
                return;
            case 18:
                z85 z85Var = (z85) obj;
                if (i == 0) {
                    int M = nm.M(16.0f) + z85Var.x0().getBottom();
                    int i2 = (z85Var.w > 0.5f ? 1 : (z85Var.w == 0.5f ? 0 : -1));
                    ch9 ch9Var = z85Var.c;
                    if (i2 > 0) {
                        ch9Var.C0(0, z85Var.r - M, null);
                        return;
                    }
                    if (ch9Var.getLayoutManager() != null) {
                        view = z85Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (z85Var.y0() + view.getTop() < 0.0f) {
                            z85Var.c.C0(0, Math.round(z85Var.y0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 19:
                yi5 yi5Var = (yi5) obj;
                if (i == 0) {
                    float f = yi5Var.E0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = yi5.v1(yi5Var).getBottom();
                        nh9 layoutManager = yi5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            yi5Var.Q.C0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (yi5Var.Q.getLayoutManager() != null) {
                            view2 = yi5Var.Q.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            yi5Var.Q.C0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 20:
                lj5 lj5Var = (lj5) obj;
                if (i == 1) {
                    lj5Var.f.r.m();
                    nm.x1(lj5Var.f.r);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    nm.x1(((pj5) obj).c);
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    nm.x1(((ek5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 24:
                mz5 mz5Var = (mz5) obj;
                if (i == 1 && mz5.h0(mz5Var).Q) {
                    nm.x1(mz5.i0(mz5Var).getSearchField());
                    return;
                }
                return;
            case 26:
                if (i == 1) {
                    nm.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                k97 k97Var = (k97) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                k97Var.i3 = z;
                if (i == 1) {
                    z2 = true;
                }
                k97Var.j3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        p04 p04Var;
        int i3;
        p04 p04Var2;
        dk4 dk4Var;
        bx3 bx3Var;
        int i4;
        ju3 ju3Var;
        int M0;
        String str;
        k2d k2dVar;
        String str2;
        byte b = this.a;
        int i5 = -1;
        boolean z = false;
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                gq2 gq2Var = (gq2) obj;
                gq2Var.w.b(gq2Var.d);
                return;
            case 1:
                uq2 uq2Var = (uq2) obj;
                if (uq2Var.z1.M1) {
                    nm.x1(uq2Var.x1.r);
                    return;
                }
                return;
            case 2:
                uq2 uq2Var2 = ((sq2) obj).f;
                int i8 = uq2.O1;
                uq2Var2.b.invalidate();
                return;
            case 3:
                oq2 oq2Var = (oq2) obj;
                oq2Var.n.F1.b(oq2Var.d);
                return;
            case 4:
            case 21:
            case 22:
            case 24:
            case 26:
            default:
                return;
            case 5:
                ((o03) obj).V0();
                return;
            case 6:
                oi3 oi3Var = (oi3) obj;
                yz0 yz0Var = oi3Var.s1;
                if (yz0Var != null) {
                    dt7 dt7Var = yz0Var.c0;
                    if (dt7Var != null && dt7Var.getTop() == yz0Var.e0) {
                        z = true;
                    }
                    oi3Var.u1 = !z;
                    yz0Var.invalidate();
                    return;
                }
                return;
            case 7:
                rl3 rl3Var = (rl3) obj;
                rl3Var.invalidate();
                rl3Var.c();
                an5 an5Var = rl3Var.N;
                if (an5Var != null) {
                    an5Var.f(true);
                    return;
                }
                return;
            case 8:
                f04 f04Var = (f04) obj;
                d04 d04Var = f04Var.c;
                w04 w04Var = f04Var.r;
                int i9 = w04.B1;
                w04Var.b.invalidate();
                if (w04Var.d && f04Var.b.M1 && (p04Var = f04Var.d) != null && p04Var.e != null) {
                    w04Var.C0();
                }
                if (f04Var.e.L0() + 7 >= d04Var.b() - 1) {
                    d04Var.F();
                    return;
                }
                return;
            case 9:
                l04 l04Var = (l04) obj;
                k04 k04Var = l04Var.c;
                b04 b04Var = l04Var.b;
                w04 w04Var2 = l04Var.s;
                int i10 = w04.B1;
                w04Var2.b.invalidate();
                if (l04Var.n < 0.0f) {
                    i3 = l04Var.d.H0();
                } else {
                    while (true) {
                        if (i7 < b04Var.getChildCount()) {
                            View childAt = b04Var.getChildAt(i7);
                            if (childAt.getY() + childAt.getHeight() > l04Var.n + b04Var.getPaddingTop()) {
                                b04Var.getClass();
                                i3 = RecyclerView.U(childAt);
                            } else {
                                i7++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 == -1) {
                        return;
                    }
                }
                int size = k04Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = k04Var.H.keyAt(size);
                        int valueAt = k04Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    l04Var.e.j(i5, true);
                }
                if (w04Var2.d && b04Var.M1 && (p04Var2 = l04Var.f) != null && p04Var2.e != null) {
                    w04Var2.C0();
                    return;
                }
                return;
            case 10:
                f24 f24Var = (f24) obj;
                x14 x14Var = f24Var.o1;
                if (x14Var != null && f24Var.p1.M1 && x14Var.s) {
                    x14Var.s = false;
                    x14Var.invalidate();
                    return;
                }
                return;
            case 11:
                h24 h24Var = (h24) obj;
                if (i2 != 0) {
                    h24Var.e0 = System.currentTimeMillis() - h24.j0;
                    h24Var.invalidate();
                    return;
                }
                return;
            case 12:
                ik4 ik4Var = (ik4) obj;
                if (ik4Var.a.M1 && (dk4Var = ik4Var.O) != null && (bx3Var = dk4Var.b) != null) {
                    if (bx3Var.e) {
                        bx3Var.m(true);
                        return;
                    } else {
                        bx3Var.l();
                        return;
                    }
                }
                return;
            case 13:
                cl4 cl4Var = (cl4) obj;
                cl4Var.J.invalidate();
                cl4Var.invalidate();
                return;
            case 14:
                ((xl4) obj).B0();
                return;
            case 15:
                ((c25) obj).G0();
                return;
            case 16:
                a45 a45Var = (a45) obj;
                a45Var.g1();
                if (a45Var.m1.M1 && !a45Var.l2) {
                    nm.x1(a45Var.b);
                    return;
                }
                return;
            case 17:
                ((d65) obj).h(i, i2);
                return;
            case 18:
                ((z85) obj).s.invalidate();
                return;
            case 19:
                yi5 yi5Var = (yi5) obj;
                dj1 dj1Var = yi5Var.D0;
                if (dj1Var == null) {
                    dj1Var = (dj1) yi5Var.K0(yi5Var.d0);
                    yi5Var.D0 = dj1Var;
                }
                int measuredHeight = dj1Var.getMeasuredHeight() - yi5.u1(yi5Var).getMeasuredHeight();
                float top = yi5Var.D0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                yi5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(yi5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                yi5Var.D0.b.setAlpha(nm.V1(1.0f, 0.0f, min));
                yi5Var.D0.f.setAlpha(nm.V1(1.0f, 0.0f, min));
                yi5Var.D0.c.setAlpha(nm.V1(0.0f, 1.0f, min2));
                int i11 = (yi5Var.E0 > 1.0f ? 1 : (yi5Var.E0 == 1.0f ? 0 : -1));
                dj1 dj1Var2 = yi5Var.D0;
                if (i11 >= 0) {
                    dj1Var2.setTranslationY(top - f);
                    return;
                } else {
                    dj1Var2.setTranslationY(0.0f);
                    return;
                }
            case 20:
                lj5 lj5Var = (lj5) obj;
                int K0 = lj5Var.r.K0();
                View childAt2 = lj5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((fo0) lj5Var.e.c).a((K0 != 0 || i4 < lj5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (ju3Var = lj5Var.t0) != null) {
                    ju3Var.f(i, i2);
                    lj5Var.o0();
                    return;
                }
                return;
            case 23:
                dn5 dn5Var = (dn5) obj;
                if (dn5Var.a.M1) {
                    nm.x1(dn5Var.fragmentView);
                    return;
                }
                return;
            case 25:
                ((z26) obj).D0();
                return;
            case 27:
                xb6 xb6Var = (xb6) recyclerView.getLayoutManager();
                q87 q87Var = (q87) obj;
                i87 i87Var = q87Var.C;
                if (q87Var.x && !q87Var.w && xb6Var != null) {
                    if (q87Var.f.b() - xb6Var.M0() < 10) {
                        nm.r(i87Var);
                        nm.h3(i87Var);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                k97 k97Var = (k97) obj;
                nh9 layoutManager = k97Var.getLayoutManager();
                l97 l97Var = k97Var.m3;
                g97 g97Var = l97Var.d;
                if (layoutManager == g97Var) {
                    M0 = g97Var.M0();
                } else {
                    M0 = l97Var.c.M0();
                }
                if (M0 != -1) {
                    i6 = M0;
                }
                if (i6 > 0) {
                    d97 d97Var = l97Var.f;
                    if (M0 > d97Var.Q0 - 5 && d97Var.y0 == 0 && (str = d97Var.w0) != null && str.length() != 0 && (k2dVar = d97Var.A0) != null && (str2 = d97Var.v0) != null) {
                        d97Var.T(true, k2dVar, str2, d97Var.w0);
                    }
                }
                k97Var.canScrollVertically(1);
                l97Var.n(!k97Var.canScrollVertically(-1));
                l97Var.b();
                return;
            case 29:
                wc7 wc7Var = (wc7) obj;
                qa1 qa1Var = wc7Var.b;
                ov ovVar = wc7Var.f;
                for (int i12 = 0; i12 < ovVar.getChildCount(); i12++) {
                    View childAt3 = ovVar.getChildAt(i12);
                    if (childAt3 instanceof pd2) {
                        ((pd2) childAt3).R3(qa1Var.getMeasuredWidth(), qa1Var.getBackgroundSizeY());
                    }
                }
                rc7 rc7Var = wc7Var.e;
                if (rc7Var != null) {
                    rc7Var.v();
                    return;
                }
                return;
        }
    }
}
