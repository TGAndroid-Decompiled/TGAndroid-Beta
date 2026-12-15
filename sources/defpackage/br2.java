package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class br2 extends xg9 {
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
                qz3 qz3Var = (qz3) obj;
                if (i == 0 && qz3Var.n >= 0.0f && !qz3Var.b.canScrollVertically(-1)) {
                    qz3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                o14 o14Var = (o14) obj;
                if (i == 1) {
                    z2 = true;
                }
                o14Var.d0 = z2;
                if (i != 0) {
                    o14Var.b0 = System.currentTimeMillis() - o14.g0;
                }
                o14Var.invalidate();
                return;
            case 15:
                if (i == 0) {
                    w25 w25Var = (w25) obj;
                    if (w25Var.i2) {
                        w25Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((o45) obj).g++;
                return;
            case 17:
                k75 k75Var = (k75) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + k75Var.q0().getBottom();
                    int i2 = (k75Var.w > 0.5f ? 1 : (k75Var.w == 0.5f ? 0 : -1));
                    gg9 gg9Var = k75Var.c;
                    if (i2 > 0) {
                        gg9Var.B0(0, k75Var.r - M, null);
                        return;
                    }
                    if (gg9Var.getLayoutManager() != null) {
                        view = k75Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (k75Var.r0() + view.getTop() < 0.0f) {
                            k75Var.c.B0(0, Math.round(k75Var.r0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                qi5 qi5Var = (qi5) obj;
                if (i == 0) {
                    float f = qi5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = qi5.o1(qi5Var).getBottom();
                        sg9 layoutManager = qi5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            qi5Var.N.B0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (qi5Var.N.getLayoutManager() != null) {
                            view2 = qi5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            qi5Var.N.B0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 19:
                ej5 ej5Var = (ej5) obj;
                if (i == 1) {
                    ej5Var.f.r.m();
                    bm.w1(ej5Var.f.r);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    bm.w1(((jj5) obj).c);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    bm.w1(((zj5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 23:
                vy5 vy5Var = (vy5) obj;
                if (i == 1 && vy5.a0(vy5Var).N) {
                    bm.w1(vy5.b0(vy5Var).getSearchField());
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
                i87 i87Var = (i87) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                i87Var.g3 = z;
                if (i == 1) {
                    z2 = true;
                }
                i87Var.h3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        uz3 uz3Var;
        int i3;
        uz3 uz3Var2;
        ij4 ij4Var;
        mw3 mw3Var;
        int i4;
        tt3 tt3Var;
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
                    tr7 tr7Var = qz0Var.W;
                    if (tr7Var != null && tr7Var.getTop() == qz0Var.b0) {
                        z = true;
                    }
                    yh3Var.r1 = !z;
                    qz0Var.invalidate();
                    return;
                }
                return;
            case 6:
                dl3 dl3Var = (dl3) obj;
                dl3Var.invalidate();
                dl3Var.c();
                xm5 xm5Var = dl3Var.K;
                if (xm5Var != null) {
                    xm5Var.f(true);
                    return;
                }
                return;
            case 7:
                kz3 kz3Var = (kz3) obj;
                iz3 iz3Var = kz3Var.c;
                b04 b04Var = kz3Var.r;
                int i10 = b04.y1;
                b04Var.b.invalidate();
                if (b04Var.d && kz3Var.b.J1 && (uz3Var = kz3Var.d) != null && uz3Var.e != null) {
                    b04Var.B0();
                }
                if (kz3Var.e.L0() + 7 >= iz3Var.b() - 1) {
                    iz3Var.F();
                    return;
                }
                return;
            case 8:
                qz3 qz3Var = (qz3) obj;
                pz3 pz3Var = qz3Var.c;
                gz3 gz3Var = qz3Var.b;
                b04 b04Var2 = qz3Var.s;
                int i11 = b04.y1;
                b04Var2.b.invalidate();
                if (qz3Var.n < 0.0f) {
                    i3 = qz3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < gz3Var.getChildCount()) {
                            View childAt = gz3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > qz3Var.n + gz3Var.getPaddingTop()) {
                                gz3Var.getClass();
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
                int size = pz3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = pz3Var.E.keyAt(size);
                        int valueAt = pz3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    qz3Var.e.j(i5, true);
                }
                if (b04Var2.d && gz3Var.J1 && (uz3Var2 = qz3Var.f) != null && uz3Var2.e != null) {
                    b04Var2.B0();
                    return;
                }
                return;
            case 9:
                m14 m14Var = (m14) obj;
                e14 e14Var = m14Var.l1;
                if (e14Var != null && m14Var.m1.J1 && e14Var.x) {
                    e14Var.x = false;
                    e14Var.invalidate();
                    return;
                }
                return;
            case 10:
                o14 o14Var = (o14) obj;
                if (i2 != 0) {
                    o14Var.b0 = System.currentTimeMillis() - o14.g0;
                    o14Var.invalidate();
                    return;
                }
                return;
            case 11:
                nj4 nj4Var = (nj4) obj;
                if (nj4Var.a.J1 && (ij4Var = nj4Var.L) != null && (mw3Var = ij4Var.b) != null) {
                    if (mw3Var.e) {
                        mw3Var.m(true);
                        return;
                    } else {
                        mw3Var.l();
                        return;
                    }
                }
                return;
            case 12:
                gk4 gk4Var = (gk4) obj;
                gk4Var.G.invalidate();
                gk4Var.invalidate();
                return;
            case 13:
                ((bl4) obj).A0();
                return;
            case 14:
                ((b15) obj).G0();
                return;
            case 15:
                w25 w25Var = (w25) obj;
                w25Var.e1();
                if (w25Var.j1.J1 && !w25Var.i2) {
                    bm.w1(w25Var.b);
                    return;
                }
                return;
            case 16:
                ((o45) obj).h(i, i2);
                return;
            case 17:
                ((k75) obj).s.invalidate();
                return;
            case 18:
                qi5 qi5Var = (qi5) obj;
                bj1 bj1Var = qi5Var.A0;
                if (bj1Var == null) {
                    bj1Var = (bj1) qi5Var.D0(qi5Var.a0);
                    qi5Var.A0 = bj1Var;
                }
                int measuredHeight = bj1Var.getMeasuredHeight() - qi5.n1(qi5Var).getMeasuredHeight();
                float top = qi5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                qi5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(qi5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                qi5Var.A0.b.setAlpha(bm.U1(1.0f, 0.0f, min));
                qi5Var.A0.f.setAlpha(bm.U1(1.0f, 0.0f, min));
                qi5Var.A0.c.setAlpha(bm.U1(0.0f, 1.0f, min2));
                int i12 = (qi5Var.B0 > 1.0f ? 1 : (qi5Var.B0 == 1.0f ? 0 : -1));
                bj1 bj1Var2 = qi5Var.A0;
                if (i12 >= 0) {
                    bj1Var2.setTranslationY(top - f);
                    return;
                } else {
                    bj1Var2.setTranslationY(0.0f);
                    return;
                }
            case 19:
                ej5 ej5Var = (ej5) obj;
                int K0 = ej5Var.r.K0();
                View childAt2 = ej5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((on0) ej5Var.e.c).a((K0 != 0 || i4 < ej5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (tt3Var = ej5Var.q0) != null) {
                    tt3Var.f(i, i2);
                    ej5Var.h0();
                    return;
                }
                return;
            case 22:
                an5 an5Var = (an5) obj;
                if (an5Var.a.J1) {
                    bm.w1(an5Var.fragmentView);
                    return;
                }
                return;
            case 25:
                qb6 qb6Var = (qb6) recyclerView.getLayoutManager();
                m77 m77Var = (m77) obj;
                d77 d77Var = m77Var.C;
                if (m77Var.x && !m77Var.w && qb6Var != null) {
                    if (m77Var.f.b() - qb6Var.M0() < 10) {
                        bm.r(d77Var);
                        bm.f3(d77Var);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                i87 i87Var = (i87) obj;
                sg9 layoutManager = i87Var.getLayoutManager();
                j87 j87Var = i87Var.k3;
                c87 c87Var = j87Var.d;
                if (layoutManager == c87Var) {
                    M0 = c87Var.M0();
                } else {
                    M0 = j87Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    z77 z77Var = j87Var.f;
                    if (M0 > z77Var.N0 - 5 && z77Var.v0 == 0 && (str = z77Var.t0) != null && str.length() != 0 && (user = z77Var.x0) != null && (str2 = z77Var.s0) != null) {
                        z77Var.T(true, user, str2, z77Var.t0);
                    }
                }
                i87Var.canScrollVertically(1);
                j87Var.n(!i87Var.canScrollVertically(-1));
                j87Var.b();
                return;
            case 27:
                zb7 zb7Var = (zb7) obj;
                ka1 ka1Var = zb7Var.b;
                cv cvVar = zb7Var.f;
                for (int i13 = 0; i13 < cvVar.getChildCount(); i13++) {
                    View childAt3 = cvVar.getChildAt(i13);
                    if (childAt3 instanceof yd2) {
                        ((yd2) childAt3).D3(ka1Var.getMeasuredWidth(), ka1Var.getBackgroundSizeY());
                    }
                }
                tb7 tb7Var = zb7Var.e;
                if (tb7Var != null) {
                    tb7Var.v();
                    return;
                }
                return;
            case 28:
                ((ed7) obj).K.invalidate();
                return;
            case 29:
                od7 od7Var = (od7) obj;
                int K02 = od7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(od7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !od7Var.W && !od7Var.F && !od7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && od7Var.E) {
                    od7Var.i0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
