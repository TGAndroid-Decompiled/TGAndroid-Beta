package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class dp2 extends kb9 {
    public final byte a;
    public final Object b;

    public dp2(Object obj, byte b) {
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
                fp2 fp2Var = (fp2) obj;
                if (i == 0) {
                    fp2Var.e = !fp2Var.d.canScrollVertically(-1);
                    fp2Var.d.canScrollVertically(1);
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
                    hl.u1(((vy2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                ax3 ax3Var = (ax3) obj;
                if (i == 0 && ax3Var.n >= 0.0f && !ax3Var.b.canScrollVertically(-1)) {
                    ax3Var.n = -1.0f;
                    return;
                }
                return;
            case 9:
                zy3 zy3Var = (zy3) obj;
                if (i == 1) {
                    z2 = true;
                }
                zy3Var.d0 = z2;
                if (i != 0) {
                    zy3Var.b0 = System.currentTimeMillis() - zy3.g0;
                }
                zy3Var.invalidate();
                return;
            case 13:
                if (i == 0) {
                    ty4 ty4Var = (ty4) obj;
                    if (ty4Var.m2) {
                        ty4Var.m2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ((n05) obj).g++;
                return;
            case 15:
                e35 e35Var = (e35) obj;
                if (i == 0) {
                    int M = hl.M(16.0f) + e35Var.o0().getBottom();
                    int i2 = (e35Var.w > 0.5f ? 1 : (e35Var.w == 0.5f ? 0 : -1));
                    ra9 ra9Var = e35Var.c;
                    if (i2 > 0) {
                        ra9Var.z0(0, e35Var.r - M, null);
                        return;
                    }
                    if (ra9Var.getLayoutManager() != null) {
                        view = e35Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (e35Var.p0() + view.getTop() < 0.0f) {
                            e35Var.c.z0(0, Math.round(e35Var.p0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                fe5 fe5Var = (fe5) obj;
                if (i == 0) {
                    float f = fe5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = fe5.m1(fe5Var).getBottom();
                        fb9 layoutManager = fe5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            fe5Var.N.z0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (fe5Var.N.getLayoutManager() != null) {
                            view2 = fe5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            fe5Var.N.z0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                te5 te5Var = (te5) obj;
                if (i == 1) {
                    te5Var.f.r.m();
                    hl.u1(te5Var.f.r);
                    return;
                }
                return;
            case 18:
                if (i == 1) {
                    hl.u1(((ze5) obj).c);
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    hl.u1(((pf5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 21:
                ku5 ku5Var = (ku5) obj;
                if (i == 1 && ku5.Y(ku5Var).L) {
                    hl.u1(ku5.Z(ku5Var).getSearchField());
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    hl.u1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 24:
                g47 g47Var = (g47) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                g47Var.f3 = z;
                if (i == 1) {
                    z2 = true;
                }
                g47Var.g3 = z2;
                return;
            case 27:
                return;
            case 28:
                if (i == 1) {
                    hl.u1(((bl7) obj).T1.getEditText());
                    return;
                }
                return;
            case 29:
                if (i == 1) {
                    hl.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ex3 ex3Var;
        int i3;
        ex3 ex3Var2;
        lg4 lg4Var;
        zt3 zt3Var;
        int i4;
        gr3 gr3Var;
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
                hp2 hp2Var = ((fp2) obj).f;
                int i9 = hp2.P1;
                hp2Var.b.invalidate();
                return;
            case 1:
                ap2 ap2Var = (ap2) obj;
                ap2Var.n.G1.b(ap2Var.d);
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
                ((cz2) obj).a1();
                return;
            case 4:
                pf3 pf3Var = (pf3) obj;
                iy0 iy0Var = pf3Var.t1;
                if (iy0Var != null) {
                    pn7 pn7Var = iy0Var.o0;
                    if (pn7Var != null && pn7Var.getTop() == iy0Var.q0) {
                        z = true;
                    }
                    pf3Var.v1 = !z;
                    iy0Var.invalidate();
                    return;
                }
                return;
            case 5:
                ui3 ui3Var = (ui3) obj;
                ui3Var.invalidate();
                ui3Var.c();
                ni5 ni5Var = ui3Var.K;
                if (ni5Var != null) {
                    ni5Var.f(true);
                    return;
                }
                return;
            case 6:
                tw3 tw3Var = (tw3) obj;
                rw3 rw3Var = tw3Var.c;
                lx3 lx3Var = tw3Var.r;
                int i10 = lx3.C1;
                lx3Var.b.invalidate();
                if (lx3Var.d && tw3Var.b.J1 && (ex3Var = tw3Var.d) != null && ex3Var.e != null) {
                    lx3Var.H0();
                }
                if (tw3Var.e.L0() + 7 >= rw3Var.b() - 1) {
                    rw3Var.F();
                    return;
                }
                return;
            case 7:
                ax3 ax3Var = (ax3) obj;
                zw3 zw3Var = ax3Var.c;
                pw3 pw3Var = ax3Var.b;
                lx3 lx3Var2 = ax3Var.s;
                int i11 = lx3.C1;
                lx3Var2.b.invalidate();
                if (ax3Var.n < 0.0f) {
                    i3 = ax3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < pw3Var.getChildCount()) {
                            View childAt = pw3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > ax3Var.n + pw3Var.getPaddingTop()) {
                                pw3Var.getClass();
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
                int size = zw3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = zw3Var.E.keyAt(size);
                        int valueAt = zw3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    ax3Var.e.j(i5, true);
                }
                if (lx3Var2.d && pw3Var.J1 && (ex3Var2 = ax3Var.f) != null && ex3Var2.e != null) {
                    lx3Var2.H0();
                    return;
                }
                return;
            case 8:
                xy3 xy3Var = (xy3) obj;
                py3 py3Var = xy3Var.p1;
                if (py3Var != null && xy3Var.q1.J1 && py3Var.x) {
                    py3Var.x = false;
                    py3Var.invalidate();
                    return;
                }
                return;
            case 9:
                zy3 zy3Var = (zy3) obj;
                if (i2 != 0) {
                    zy3Var.b0 = System.currentTimeMillis() - zy3.g0;
                    zy3Var.invalidate();
                    return;
                }
                return;
            case 10:
                qg4 qg4Var = (qg4) obj;
                if (qg4Var.a.J1 && (lg4Var = qg4Var.L) != null && (zt3Var = lg4Var.b) != null) {
                    if (zt3Var.e) {
                        zt3Var.k(true);
                        return;
                    } else {
                        zt3Var.d();
                        return;
                    }
                }
                return;
            case 11:
                ih4 ih4Var = (ih4) obj;
                ih4Var.G.invalidate();
                ih4Var.invalidate();
                return;
            case 12:
                ((ei4) obj).G0();
                return;
            case 13:
                ty4 ty4Var = (ty4) obj;
                ty4Var.k1();
                if (ty4Var.n1.J1 && !ty4Var.m2) {
                    hl.u1(ty4Var.b);
                    return;
                }
                return;
            case 14:
                ((n05) obj).h(i, i2);
                return;
            case 15:
                ((e35) obj).s.invalidate();
                return;
            case 16:
                fe5 fe5Var = (fe5) obj;
                rh1 rh1Var = fe5Var.A0;
                if (rh1Var == null) {
                    rh1Var = (rh1) fe5Var.B0(fe5Var.a0);
                    fe5Var.A0 = rh1Var;
                }
                int measuredHeight = rh1Var.getMeasuredHeight() - fe5.l1(fe5Var).getMeasuredHeight();
                float top = fe5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                fe5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(fe5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                fe5Var.A0.b.setAlpha(hl.S1(1.0f, 0.0f, min));
                fe5Var.A0.f.setAlpha(hl.S1(1.0f, 0.0f, min));
                fe5Var.A0.c.setAlpha(hl.S1(0.0f, 1.0f, min2));
                int i12 = (fe5Var.B0 > 1.0f ? 1 : (fe5Var.B0 == 1.0f ? 0 : -1));
                rh1 rh1Var2 = fe5Var.A0;
                if (i12 >= 0) {
                    rh1Var2.setTranslationY(top - f);
                    return;
                } else {
                    rh1Var2.setTranslationY(0.0f);
                    return;
                }
            case 17:
                te5 te5Var = (te5) obj;
                int K0 = te5Var.r.K0();
                View childAt2 = te5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((fm0) te5Var.e.c).a((K0 != 0 || i4 < te5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (gr3Var = te5Var.q0) != null) {
                    gr3Var.f(i, i2);
                    te5Var.f0();
                    return;
                }
                return;
            case 20:
                ri5 ri5Var = (ri5) obj;
                if (ri5Var.a.J1) {
                    hl.u1(ri5Var.fragmentView);
                    return;
                }
                return;
            case 23:
                e76 e76Var = (e76) recyclerView.getLayoutManager();
                k37 k37Var = (k37) obj;
                b37 b37Var = k37Var.C;
                if (k37Var.x && !k37Var.w && e76Var != null) {
                    if (k37Var.f.b() - e76Var.M0() < 10) {
                        hl.r(b37Var);
                        hl.d3(b37Var);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                g47 g47Var = (g47) obj;
                fb9 layoutManager = g47Var.getLayoutManager();
                h47 h47Var = g47Var.j3;
                a47 a47Var = h47Var.d;
                if (layoutManager == a47Var) {
                    M0 = a47Var.M0();
                } else {
                    M0 = h47Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    x37 x37Var = h47Var.f;
                    if (M0 > x37Var.N0 - 5 && x37Var.v0 == 0 && (str = x37Var.t0) != null && str.length() != 0 && (user = x37Var.x0) != null && (str2 = x37Var.s0) != null) {
                        x37Var.T(true, user, str2, x37Var.t0);
                    }
                }
                g47Var.canScrollVertically(1);
                h47Var.n(!g47Var.canScrollVertically(-1));
                h47Var.b();
                return;
            case 25:
                v77 v77Var = (v77) obj;
                y81 y81Var = v77Var.b;
                fu fuVar = v77Var.f;
                for (int i13 = 0; i13 < fuVar.getChildCount(); i13++) {
                    View childAt3 = fuVar.getChildAt(i13);
                    if (childAt3 instanceof fc2) {
                        ((fc2) childAt3).B3(y81Var.getMeasuredWidth(), y81Var.getBackgroundSizeY());
                    }
                }
                p77 p77Var = v77Var.e;
                if (p77Var != null) {
                    p77Var.v();
                    return;
                }
                return;
            case 26:
                ((z87) obj).K.invalidate();
                return;
            case 27:
                i97 i97Var = (i97) obj;
                int K02 = i97Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(i97Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !i97Var.W && !i97Var.F && !i97Var.y.isEmpty() && K02 + i6 >= b2 - 5 && i97Var.E) {
                    i97Var.g0();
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
