package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class br2 extends rg9 {
    public final byte a;
    public final Object b;

    public br2(Object obj, byte b) {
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
            case 1:
                gr2 gr2Var = (gr2) obj;
                if (i == 0) {
                    gr2Var.e = !gr2Var.d.canScrollVertically(-1);
                    gr2Var.d.canScrollVertically(1);
                    return;
                }
                return;
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case 13:
            case 14:
            case 22:
            case 25:
            case 27:
            case 28:
            case 29:
            default:
                return;
            case 3:
                if (i == 1) {
                    bm.w1(((b13) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                nz3 nz3Var = (nz3) obj;
                if (i == 0 && nz3Var.n >= 0.0f && !nz3Var.b.canScrollVertically(-1)) {
                    nz3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                l14 l14Var = (l14) obj;
                if (i == 1) {
                    z2 = true;
                }
                l14Var.d0 = z2;
                if (i != 0) {
                    l14Var.b0 = System.currentTimeMillis() - l14.g0;
                }
                l14Var.invalidate();
                return;
            case 15:
                if (i == 0) {
                    r25 r25Var = (r25) obj;
                    if (r25Var.i2) {
                        r25Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((j45) obj).g++;
                return;
            case 17:
                f75 f75Var = (f75) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + f75Var.q0().getBottom();
                    int i2 = (f75Var.w > 0.5f ? 1 : (f75Var.w == 0.5f ? 0 : -1));
                    ag9 ag9Var = f75Var.c;
                    if (i2 > 0) {
                        ag9Var.B0(0, f75Var.r - M, null);
                        return;
                    }
                    if (ag9Var.getLayoutManager() != null) {
                        view = f75Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (f75Var.r0() + view.getTop() < 0.0f) {
                            f75Var.c.B0(0, Math.round(f75Var.r0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                li5 li5Var = (li5) obj;
                if (i == 0) {
                    float f = li5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = li5.o1(li5Var).getBottom();
                        mg9 layoutManager = li5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            li5Var.N.B0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (li5Var.N.getLayoutManager() != null) {
                            view2 = li5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            li5Var.N.B0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 19:
                zi5 zi5Var = (zi5) obj;
                if (i == 1) {
                    zi5Var.f.r.m();
                    bm.w1(zi5Var.f.r);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    bm.w1(((ej5) obj).c);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    bm.w1(((uj5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 23:
                qy5 qy5Var = (qy5) obj;
                if (i == 1 && qy5.a0(qy5Var).N) {
                    bm.w1(qy5.b0(qy5Var).getSearchField());
                    return;
                }
                return;
            case 24:
                if (i == 1) {
                    bm.w1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 26:
                c87 c87Var = (c87) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c87Var.g3 = z;
                if (i == 1) {
                    z2 = true;
                }
                c87Var.h3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rz3 rz3Var;
        int i3;
        rz3 rz3Var2;
        fj4 fj4Var;
        jw3 jw3Var;
        int i4;
        qt3 qt3Var;
        int M0;
        String str;
        TLRPC.User user;
        String str2;
        byte b = this.a;
        int i5 = -1;
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        boolean z2 = false;
        int i8 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ir2 ir2Var = (ir2) obj;
                if (ir2Var.w1.J1) {
                    bm.w1(ir2Var.u1.r);
                    return;
                }
                return;
            case 1:
                ir2 ir2Var2 = ((gr2) obj).f;
                int i9 = ir2.L1;
                ir2Var2.b.invalidate();
                return;
            case 2:
                cr2 cr2Var = (cr2) obj;
                cr2Var.n.C1.b(cr2Var.d);
                return;
            case 3:
            case 20:
            case 21:
            case 23:
            case 24:
            default:
                return;
            case 4:
                ((i13) obj).U0();
                return;
            case 5:
                yh3 yh3Var = (yh3) obj;
                qz0 qz0Var = yh3Var.p1;
                if (qz0Var != null) {
                    nr7 nr7Var = qz0Var.W;
                    if (nr7Var != null && nr7Var.getTop() == qz0Var.b0) {
                        z = true;
                    }
                    yh3Var.r1 = !z;
                    qz0Var.invalidate();
                    return;
                }
                return;
            case 6:
                cl3 cl3Var = (cl3) obj;
                cl3Var.invalidate();
                cl3Var.c();
                sm5 sm5Var = cl3Var.K;
                if (sm5Var != null) {
                    sm5Var.f(true);
                    return;
                }
                return;
            case 7:
                hz3 hz3Var = (hz3) obj;
                fz3 fz3Var = hz3Var.c;
                yz3 yz3Var = hz3Var.r;
                int i10 = yz3.y1;
                yz3Var.b.invalidate();
                if (yz3Var.d && hz3Var.b.J1 && (rz3Var = hz3Var.d) != null && rz3Var.e != null) {
                    yz3Var.B0();
                }
                if (hz3Var.e.L0() + 7 >= fz3Var.b() - 1) {
                    fz3Var.F();
                    return;
                }
                return;
            case 8:
                nz3 nz3Var = (nz3) obj;
                mz3 mz3Var = nz3Var.c;
                dz3 dz3Var = nz3Var.b;
                yz3 yz3Var2 = nz3Var.s;
                int i11 = yz3.y1;
                yz3Var2.b.invalidate();
                if (nz3Var.n < 0.0f) {
                    i3 = nz3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < dz3Var.getChildCount()) {
                            View childAt = dz3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > nz3Var.n + dz3Var.getPaddingTop()) {
                                dz3Var.getClass();
                                i3 = RecyclerView.T(childAt);
                            } else {
                                i8++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 == -1) {
                        return;
                    }
                }
                int size = mz3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = mz3Var.E.keyAt(size);
                        int valueAt = mz3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    nz3Var.e.j(i5, true);
                }
                if (yz3Var2.d && dz3Var.J1 && (rz3Var2 = nz3Var.f) != null && rz3Var2.e != null) {
                    yz3Var2.B0();
                    return;
                }
                return;
            case 9:
                j14 j14Var = (j14) obj;
                b14 b14Var = j14Var.l1;
                if (b14Var != null && j14Var.m1.J1 && b14Var.x) {
                    b14Var.x = false;
                    b14Var.invalidate();
                    return;
                }
                return;
            case 10:
                l14 l14Var = (l14) obj;
                if (i2 != 0) {
                    l14Var.b0 = System.currentTimeMillis() - l14.g0;
                    l14Var.invalidate();
                    return;
                }
                return;
            case 11:
                kj4 kj4Var = (kj4) obj;
                if (kj4Var.a.J1 && (fj4Var = kj4Var.L) != null && (jw3Var = fj4Var.b) != null) {
                    if (jw3Var.e) {
                        jw3Var.m(true);
                        return;
                    } else {
                        jw3Var.l();
                        return;
                    }
                }
                return;
            case 12:
                dk4 dk4Var = (dk4) obj;
                dk4Var.G.invalidate();
                dk4Var.invalidate();
                return;
            case 13:
                ((yk4) obj).A0();
                return;
            case 14:
                ((w05) obj).G0();
                return;
            case 15:
                r25 r25Var = (r25) obj;
                r25Var.e1();
                if (r25Var.j1.J1 && !r25Var.i2) {
                    bm.w1(r25Var.b);
                    return;
                }
                return;
            case 16:
                ((j45) obj).h(i, i2);
                return;
            case 17:
                ((f75) obj).s.invalidate();
                return;
            case 18:
                li5 li5Var = (li5) obj;
                bj1 bj1Var = li5Var.A0;
                if (bj1Var == null) {
                    bj1Var = (bj1) li5Var.D0(li5Var.a0);
                    li5Var.A0 = bj1Var;
                }
                int measuredHeight = bj1Var.getMeasuredHeight() - li5.n1(li5Var).getMeasuredHeight();
                float top = li5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                li5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(li5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                li5Var.A0.b.setAlpha(bm.U1(1.0f, 0.0f, min));
                li5Var.A0.f.setAlpha(bm.U1(1.0f, 0.0f, min));
                li5Var.A0.c.setAlpha(bm.U1(0.0f, 1.0f, min2));
                int i12 = (li5Var.B0 > 1.0f ? 1 : (li5Var.B0 == 1.0f ? 0 : -1));
                bj1 bj1Var2 = li5Var.A0;
                if (i12 >= 0) {
                    bj1Var2.setTranslationY(top - f);
                    return;
                } else {
                    bj1Var2.setTranslationY(0.0f);
                    return;
                }
            case 19:
                zi5 zi5Var = (zi5) obj;
                int K0 = zi5Var.r.K0();
                View childAt2 = zi5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((on0) zi5Var.e.c).a((K0 != 0 || i4 < zi5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (qt3Var = zi5Var.q0) != null) {
                    qt3Var.f(i, i2);
                    zi5Var.h0();
                    return;
                }
                return;
            case 22:
                vm5 vm5Var = (vm5) obj;
                if (vm5Var.a.J1) {
                    bm.w1(vm5Var.fragmentView);
                    return;
                }
                return;
            case 25:
                lb6 lb6Var = (lb6) recyclerView.getLayoutManager();
                g77 g77Var = (g77) obj;
                x67 x67Var = g77Var.C;
                if (g77Var.x && !g77Var.w && lb6Var != null) {
                    if (g77Var.f.b() - lb6Var.M0() < 10) {
                        bm.r(x67Var);
                        bm.f3(x67Var);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                c87 c87Var = (c87) obj;
                mg9 layoutManager = c87Var.getLayoutManager();
                d87 d87Var = c87Var.k3;
                w77 w77Var = d87Var.d;
                if (layoutManager == w77Var) {
                    M0 = w77Var.M0();
                } else {
                    M0 = d87Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    t77 t77Var = d87Var.f;
                    if (M0 > t77Var.N0 - 5 && t77Var.v0 == 0 && (str = t77Var.t0) != null && str.length() != 0 && (user = t77Var.x0) != null && (str2 = t77Var.s0) != null) {
                        t77Var.T(true, user, str2, t77Var.t0);
                    }
                }
                c87Var.canScrollVertically(1);
                d87Var.n(!c87Var.canScrollVertically(-1));
                d87Var.b();
                return;
            case 27:
                sb7 sb7Var = (sb7) obj;
                ka1 ka1Var = sb7Var.b;
                cv cvVar = sb7Var.f;
                for (int i13 = 0; i13 < cvVar.getChildCount(); i13++) {
                    View childAt3 = cvVar.getChildAt(i13);
                    if (childAt3 instanceof yd2) {
                        ((yd2) childAt3).C3(ka1Var.getMeasuredWidth(), ka1Var.getBackgroundSizeY());
                    }
                }
                mb7 mb7Var = sb7Var.e;
                if (mb7Var != null) {
                    mb7Var.v();
                    return;
                }
                return;
            case 28:
                ((yc7) obj).K.invalidate();
                return;
            case 29:
                id7 id7Var = (id7) obj;
                int K02 = id7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(id7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !id7Var.W && !id7Var.F && !id7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && id7Var.E) {
                    id7Var.i0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
