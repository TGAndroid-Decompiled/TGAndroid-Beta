package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class cp2 extends da9 {
    public final byte a;
    public final Object b;

    public cp2(Object obj, byte b) {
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
            case 0:
                ep2 ep2Var = (ep2) obj;
                if (i == 0) {
                    ep2Var.e = !ep2Var.d.canScrollVertically(-1);
                    ep2Var.d.canScrollVertically(1);
                    return;
                }
                return;
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 10:
            case 11:
            case 12:
            case 20:
            case 23:
            case 25:
            case 26:
            default:
                return;
            case 2:
                if (i == 1) {
                    gl.u1(((ty2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                xw3 xw3Var = (xw3) obj;
                if (i == 0 && xw3Var.n >= 0.0f && !xw3Var.b.canScrollVertically(-1)) {
                    xw3Var.n = -1.0f;
                    return;
                }
                return;
            case 9:
                wy3 wy3Var = (wy3) obj;
                if (i == 1) {
                    z2 = true;
                }
                wy3Var.d0 = z2;
                if (i != 0) {
                    wy3Var.b0 = System.currentTimeMillis() - wy3.g0;
                }
                wy3Var.invalidate();
                return;
            case 13:
                if (i == 0) {
                    yx4 yx4Var = (yx4) obj;
                    if (yx4Var.m2) {
                        yx4Var.m2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ((sz4) obj).g++;
                return;
            case 15:
                j25 j25Var = (j25) obj;
                if (i == 0) {
                    int M = gl.M(16.0f) + j25Var.n0().getBottom();
                    int i2 = (j25Var.w > 0.5f ? 1 : (j25Var.w == 0.5f ? 0 : -1));
                    l99 l99Var = j25Var.c;
                    if (i2 > 0) {
                        l99Var.z0(0, j25Var.r - M, null);
                        return;
                    }
                    if (l99Var.getLayoutManager() != null) {
                        view = j25Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (j25Var.o0() + view.getTop() < 0.0f) {
                            j25Var.c.z0(0, Math.round(j25Var.o0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                bd5 bd5Var = (bd5) obj;
                if (i == 0) {
                    float f = bd5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = bd5.m1(bd5Var).getBottom();
                        y99 layoutManager = bd5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            bd5Var.N.z0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (bd5Var.N.getLayoutManager() != null) {
                            view2 = bd5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            bd5Var.N.z0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                pd5 pd5Var = (pd5) obj;
                if (i == 1) {
                    pd5Var.f.r.m();
                    gl.u1(pd5Var.f.r);
                    return;
                }
                return;
            case 18:
                if (i == 1) {
                    gl.u1(((vd5) obj).c);
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    gl.u1(((le5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 21:
                ht5 ht5Var = (ht5) obj;
                if (i == 1 && ht5.X(ht5Var).L) {
                    gl.u1(ht5.Y(ht5Var).getSearchField());
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    gl.u1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 24:
                e37 e37Var = (e37) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                e37Var.f3 = z;
                if (i == 1) {
                    z2 = true;
                }
                e37Var.g3 = z2;
                return;
            case 27:
                return;
            case 28:
                if (i == 1) {
                    gl.u1(((zj7) obj).T1.getEditText());
                    return;
                }
                return;
            case 29:
                if (i == 1) {
                    gl.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bx3 bx3Var;
        int i3;
        bx3 bx3Var2;
        fg4 fg4Var;
        vt3 vt3Var;
        int i4;
        dr3 dr3Var;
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
                gp2 gp2Var = ((ep2) obj).f;
                int i9 = gp2.P1;
                gp2Var.b.invalidate();
                return;
            case 1:
                zo2 zo2Var = (zo2) obj;
                zo2Var.n.G1.b(zo2Var.d);
                return;
            case 2:
            case 18:
            case 19:
            case 21:
            case 22:
            case 28:
            case 29:
            default:
                return;
            case 3:
                ((az2) obj).a1();
                return;
            case 4:
                mf3 mf3Var = (mf3) obj;
                iy0 iy0Var = mf3Var.t1;
                if (iy0Var != null) {
                    nm7 nm7Var = iy0Var.i0;
                    if (nm7Var != null && nm7Var.getTop() == iy0Var.k0) {
                        z = true;
                    }
                    mf3Var.v1 = !z;
                    iy0Var.invalidate();
                    return;
                }
                return;
            case 5:
                ri3 ri3Var = (ri3) obj;
                ri3Var.invalidate();
                ri3Var.c();
                jh5 jh5Var = ri3Var.K;
                if (jh5Var != null) {
                    jh5Var.f(true);
                    return;
                }
                return;
            case 6:
                qw3 qw3Var = (qw3) obj;
                ow3 ow3Var = qw3Var.c;
                ix3 ix3Var = qw3Var.r;
                int i10 = ix3.C1;
                ix3Var.b.invalidate();
                if (ix3Var.d && qw3Var.b.J1 && (bx3Var = qw3Var.d) != null && bx3Var.e != null) {
                    ix3Var.H0();
                }
                if (qw3Var.e.L0() + 7 >= ow3Var.b() - 1) {
                    ow3Var.F();
                    return;
                }
                return;
            case 7:
                xw3 xw3Var = (xw3) obj;
                ww3 ww3Var = xw3Var.c;
                mw3 mw3Var = xw3Var.b;
                ix3 ix3Var2 = xw3Var.s;
                int i11 = ix3.C1;
                ix3Var2.b.invalidate();
                if (xw3Var.n < 0.0f) {
                    i3 = xw3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < mw3Var.getChildCount()) {
                            View childAt = mw3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > xw3Var.n + mw3Var.getPaddingTop()) {
                                mw3Var.getClass();
                                i3 = RecyclerView.S(childAt);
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
                int size = ww3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = ww3Var.E.keyAt(size);
                        int valueAt = ww3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    xw3Var.e.j(i5, true);
                }
                if (ix3Var2.d && mw3Var.J1 && (bx3Var2 = xw3Var.f) != null && bx3Var2.e != null) {
                    ix3Var2.H0();
                    return;
                }
                return;
            case 8:
                uy3 uy3Var = (uy3) obj;
                my3 my3Var = uy3Var.p1;
                if (my3Var != null && uy3Var.q1.J1 && my3Var.x) {
                    my3Var.x = false;
                    my3Var.invalidate();
                    return;
                }
                return;
            case 9:
                wy3 wy3Var = (wy3) obj;
                if (i2 != 0) {
                    wy3Var.b0 = System.currentTimeMillis() - wy3.g0;
                    wy3Var.invalidate();
                    return;
                }
                return;
            case 10:
                kg4 kg4Var = (kg4) obj;
                if (kg4Var.a.J1 && (fg4Var = kg4Var.L) != null && (vt3Var = fg4Var.b) != null) {
                    if (vt3Var.e) {
                        vt3Var.k(true);
                        return;
                    } else {
                        vt3Var.d();
                        return;
                    }
                }
                return;
            case 11:
                ch4 ch4Var = (ch4) obj;
                ch4Var.G.invalidate();
                ch4Var.invalidate();
                return;
            case 12:
                ((xh4) obj).G0();
                return;
            case 13:
                yx4 yx4Var = (yx4) obj;
                yx4Var.k1();
                if (yx4Var.n1.J1 && !yx4Var.m2) {
                    gl.u1(yx4Var.b);
                    return;
                }
                return;
            case 14:
                ((sz4) obj).h(i, i2);
                return;
            case 15:
                ((j25) obj).s.invalidate();
                return;
            case 16:
                bd5 bd5Var = (bd5) obj;
                rh1 rh1Var = bd5Var.A0;
                if (rh1Var == null) {
                    rh1Var = (rh1) bd5Var.B0(bd5Var.a0);
                    bd5Var.A0 = rh1Var;
                }
                int measuredHeight = rh1Var.getMeasuredHeight() - bd5.l1(bd5Var).getMeasuredHeight();
                float top = bd5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                bd5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(bd5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                bd5Var.A0.b.setAlpha(gl.S1(1.0f, 0.0f, min));
                bd5Var.A0.f.setAlpha(gl.S1(1.0f, 0.0f, min));
                bd5Var.A0.c.setAlpha(gl.S1(0.0f, 1.0f, min2));
                int i12 = (bd5Var.B0 > 1.0f ? 1 : (bd5Var.B0 == 1.0f ? 0 : -1));
                rh1 rh1Var2 = bd5Var.A0;
                if (i12 >= 0) {
                    rh1Var2.setTranslationY(top - f);
                    return;
                } else {
                    rh1Var2.setTranslationY(0.0f);
                    return;
                }
            case 17:
                pd5 pd5Var = (pd5) obj;
                int K0 = pd5Var.r.K0();
                View childAt2 = pd5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((fm0) pd5Var.e.c).a((K0 != 0 || i4 < pd5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (dr3Var = pd5Var.q0) != null) {
                    dr3Var.f(i, i2);
                    pd5Var.e0();
                    return;
                }
                return;
            case 20:
                mh5 mh5Var = (mh5) obj;
                if (mh5Var.a.J1) {
                    gl.u1(mh5Var.fragmentView);
                    return;
                }
                return;
            case 23:
                a66 a66Var = (a66) recyclerView.getLayoutManager();
                i27 i27Var = (i27) obj;
                z17 z17Var = i27Var.C;
                if (i27Var.x && !i27Var.w && a66Var != null) {
                    if (i27Var.f.b() - a66Var.M0() < 10) {
                        gl.r(z17Var);
                        gl.d3(z17Var);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                e37 e37Var = (e37) obj;
                y99 layoutManager = e37Var.getLayoutManager();
                f37 f37Var = e37Var.j3;
                y27 y27Var = f37Var.d;
                if (layoutManager == y27Var) {
                    M0 = y27Var.M0();
                } else {
                    M0 = f37Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    v27 v27Var = f37Var.f;
                    if (M0 > v27Var.N0 - 5 && v27Var.v0 == 0 && (str = v27Var.t0) != null && str.length() != 0 && (user = v27Var.x0) != null && (str2 = v27Var.s0) != null) {
                        v27Var.T(true, user, str2, v27Var.t0);
                    }
                }
                e37Var.canScrollVertically(1);
                f37Var.n(!e37Var.canScrollVertically(-1));
                f37Var.b();
                return;
            case 25:
                t67 t67Var = (t67) obj;
                y81 y81Var = t67Var.b;
                fu fuVar = t67Var.f;
                for (int i13 = 0; i13 < fuVar.getChildCount(); i13++) {
                    View childAt3 = fuVar.getChildAt(i13);
                    if (childAt3 instanceof ec2) {
                        ((ec2) childAt3).B3(y81Var.getMeasuredWidth(), y81Var.getBackgroundSizeY());
                    }
                }
                n67 n67Var = t67Var.e;
                if (n67Var != null) {
                    n67Var.v();
                    return;
                }
                return;
            case 26:
                ((x77) obj).K.invalidate();
                return;
            case 27:
                g87 g87Var = (g87) obj;
                int K02 = g87Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(g87Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !g87Var.W && !g87Var.F && !g87Var.y.isEmpty() && K02 + i6 >= b2 - 5 && g87Var.E) {
                    g87Var.f0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
