package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class hq2 extends fd9 {
    public final byte a;
    public final Object b;

    public hq2(Object obj, byte b) {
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
                mq2 mq2Var = (mq2) obj;
                if (i == 0) {
                    mq2Var.e = !mq2Var.d.canScrollVertically(-1);
                    mq2Var.d.canScrollVertically(1);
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
            case 21:
            case 24:
            case 26:
            case 27:
            default:
                return;
            case 3:
                if (i == 1) {
                    pl.v1(((i03) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                sy3 sy3Var = (sy3) obj;
                if (i == 0 && sy3Var.n >= 0.0f && !sy3Var.b.canScrollVertically(-1)) {
                    sy3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                r04 r04Var = (r04) obj;
                if (i == 1) {
                    z2 = true;
                }
                r04Var.d0 = z2;
                if (i != 0) {
                    r04Var.b0 = System.currentTimeMillis() - r04.g0;
                }
                r04Var.invalidate();
                return;
            case 14:
                if (i == 0) {
                    l05 l05Var = (l05) obj;
                    if (l05Var.i2) {
                        l05Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((f25) obj).g++;
                return;
            case 16:
                x45 x45Var = (x45) obj;
                if (i == 0) {
                    int M = pl.M(16.0f) + x45Var.p0().getBottom();
                    int i2 = (x45Var.w > 0.5f ? 1 : (x45Var.w == 0.5f ? 0 : -1));
                    mc9 mc9Var = x45Var.c;
                    if (i2 > 0) {
                        mc9Var.A0(0, x45Var.r - M, null);
                        return;
                    }
                    if (mc9Var.getLayoutManager() != null) {
                        view = x45Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (x45Var.q0() + view.getTop() < 0.0f) {
                            x45Var.c.A0(0, Math.round(x45Var.q0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                zf5 zf5Var = (zf5) obj;
                if (i == 0) {
                    float f = zf5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = zf5.n1(zf5Var).getBottom();
                        ad9 layoutManager = zf5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            zf5Var.N.A0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (zf5Var.N.getLayoutManager() != null) {
                            view2 = zf5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            zf5Var.N.A0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                ng5 ng5Var = (ng5) obj;
                if (i == 1) {
                    ng5Var.f.r.m();
                    pl.v1(ng5Var.f.r);
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    pl.v1(((tg5) obj).c);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    pl.v1(((ih5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 22:
                ew5 ew5Var = (ew5) obj;
                if (i == 1 && ew5.Z(ew5Var).N) {
                    pl.v1(ew5.a0(ew5Var).getSearchField());
                    return;
                }
                return;
            case 23:
                if (i == 1) {
                    pl.v1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 25:
                z57 z57Var = (z57) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                z57Var.f3 = z;
                if (i == 1) {
                    z2 = true;
                }
                z57Var.g3 = z2;
                return;
            case 28:
                return;
            case 29:
                if (i == 1) {
                    pl.v1(((rm7) obj).P1.getEditText());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wy3 wy3Var;
        int i3;
        wy3 wy3Var2;
        ci4 ci4Var;
        ov3 ov3Var;
        int i4;
        vs3 vs3Var;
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
                oq2 oq2Var = (oq2) obj;
                if (oq2Var.w1.J1) {
                    pl.v1(oq2Var.u1.r);
                    return;
                }
                return;
            case 1:
                oq2 oq2Var2 = ((mq2) obj).f;
                int i9 = oq2.L1;
                oq2Var2.b.invalidate();
                return;
            case 2:
                iq2 iq2Var = (iq2) obj;
                iq2Var.n.C1.b(iq2Var.d);
                return;
            case 3:
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                return;
            case 4:
                ((p03) obj).U0();
                return;
            case 5:
                ch3 ch3Var = (ch3) obj;
                gz0 gz0Var = ch3Var.p1;
                if (gz0Var != null) {
                    fp7 fp7Var = gz0Var.s0;
                    if (fp7Var != null && fp7Var.getTop() == gz0Var.u0) {
                        z = true;
                    }
                    ch3Var.r1 = !z;
                    gz0Var.invalidate();
                    return;
                }
                return;
            case 6:
                hk3 hk3Var = (hk3) obj;
                hk3Var.invalidate();
                hk3Var.c();
                gk5 gk5Var = hk3Var.K;
                if (gk5Var != null) {
                    gk5Var.f(true);
                    return;
                }
                return;
            case 7:
                my3 my3Var = (my3) obj;
                ky3 ky3Var = my3Var.c;
                dz3 dz3Var = my3Var.r;
                int i10 = dz3.y1;
                dz3Var.b.invalidate();
                if (dz3Var.d && my3Var.b.J1 && (wy3Var = my3Var.d) != null && wy3Var.e != null) {
                    dz3Var.B0();
                }
                if (my3Var.e.L0() + 7 >= ky3Var.b() - 1) {
                    ky3Var.F();
                    return;
                }
                return;
            case 8:
                sy3 sy3Var = (sy3) obj;
                ry3 ry3Var = sy3Var.c;
                iy3 iy3Var = sy3Var.b;
                dz3 dz3Var2 = sy3Var.s;
                int i11 = dz3.y1;
                dz3Var2.b.invalidate();
                if (sy3Var.n < 0.0f) {
                    i3 = sy3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < iy3Var.getChildCount()) {
                            View childAt = iy3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > sy3Var.n + iy3Var.getPaddingTop()) {
                                iy3Var.getClass();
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
                int size = ry3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = ry3Var.E.keyAt(size);
                        int valueAt = ry3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    sy3Var.e.j(i5, true);
                }
                if (dz3Var2.d && iy3Var.J1 && (wy3Var2 = sy3Var.f) != null && wy3Var2.e != null) {
                    dz3Var2.B0();
                    return;
                }
                return;
            case 9:
                p04 p04Var = (p04) obj;
                h04 h04Var = p04Var.l1;
                if (h04Var != null && p04Var.m1.J1 && h04Var.x) {
                    h04Var.x = false;
                    h04Var.invalidate();
                    return;
                }
                return;
            case 10:
                r04 r04Var = (r04) obj;
                if (i2 != 0) {
                    r04Var.b0 = System.currentTimeMillis() - r04.g0;
                    r04Var.invalidate();
                    return;
                }
                return;
            case 11:
                hi4 hi4Var = (hi4) obj;
                if (hi4Var.a.J1 && (ci4Var = hi4Var.L) != null && (ov3Var = ci4Var.b) != null) {
                    if (ov3Var.e) {
                        ov3Var.m(true);
                        return;
                    } else {
                        ov3Var.l();
                        return;
                    }
                }
                return;
            case 12:
                aj4 aj4Var = (aj4) obj;
                aj4Var.G.invalidate();
                aj4Var.invalidate();
                return;
            case 13:
                ((wj4) obj).A0();
                return;
            case 14:
                l05 l05Var = (l05) obj;
                l05Var.e1();
                if (l05Var.j1.J1 && !l05Var.i2) {
                    pl.v1(l05Var.b);
                    return;
                }
                return;
            case 15:
                ((f25) obj).h(i, i2);
                return;
            case 16:
                ((x45) obj).s.invalidate();
                return;
            case 17:
                zf5 zf5Var = (zf5) obj;
                ri1 ri1Var = zf5Var.A0;
                if (ri1Var == null) {
                    ri1Var = (ri1) zf5Var.C0(zf5Var.a0);
                    zf5Var.A0 = ri1Var;
                }
                int measuredHeight = ri1Var.getMeasuredHeight() - zf5.m1(zf5Var).getMeasuredHeight();
                float top = zf5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                zf5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(zf5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                zf5Var.A0.b.setAlpha(pl.T1(1.0f, 0.0f, min));
                zf5Var.A0.f.setAlpha(pl.T1(1.0f, 0.0f, min));
                zf5Var.A0.c.setAlpha(pl.T1(0.0f, 1.0f, min2));
                int i12 = (zf5Var.B0 > 1.0f ? 1 : (zf5Var.B0 == 1.0f ? 0 : -1));
                ri1 ri1Var2 = zf5Var.A0;
                if (i12 >= 0) {
                    ri1Var2.setTranslationY(top - f);
                    return;
                } else {
                    ri1Var2.setTranslationY(0.0f);
                    return;
                }
            case 18:
                ng5 ng5Var = (ng5) obj;
                int K0 = ng5Var.r.K0();
                View childAt2 = ng5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((dn0) ng5Var.e.c).a((K0 != 0 || i4 < ng5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (vs3Var = ng5Var.q0) != null) {
                    vs3Var.f(i, i2);
                    ng5Var.g0();
                    return;
                }
                return;
            case 21:
                jk5 jk5Var = (jk5) obj;
                if (jk5Var.a.J1) {
                    pl.v1(jk5Var.fragmentView);
                    return;
                }
                return;
            case 24:
                w86 w86Var = (w86) recyclerView.getLayoutManager();
                d57 d57Var = (d57) obj;
                u47 u47Var = d57Var.C;
                if (d57Var.x && !d57Var.w && w86Var != null) {
                    if (d57Var.f.b() - w86Var.M0() < 10) {
                        pl.r(u47Var);
                        pl.e3(u47Var);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                z57 z57Var = (z57) obj;
                ad9 layoutManager = z57Var.getLayoutManager();
                a67 a67Var = z57Var.j3;
                t57 t57Var = a67Var.d;
                if (layoutManager == t57Var) {
                    M0 = t57Var.M0();
                } else {
                    M0 = a67Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    q57 q57Var = a67Var.f;
                    if (M0 > q57Var.N0 - 5 && q57Var.v0 == 0 && (str = q57Var.t0) != null && str.length() != 0 && (user = q57Var.x0) != null && (str2 = q57Var.s0) != null) {
                        q57Var.T(true, user, str2, q57Var.t0);
                    }
                }
                z57Var.canScrollVertically(1);
                a67Var.n(!z57Var.canScrollVertically(-1));
                a67Var.b();
                return;
            case 26:
                q97 q97Var = (q97) obj;
                x91 x91Var = q97Var.b;
                su suVar = q97Var.f;
                for (int i13 = 0; i13 < suVar.getChildCount(); i13++) {
                    View childAt3 = suVar.getChildAt(i13);
                    if (childAt3 instanceof md2) {
                        ((md2) childAt3).B3(x91Var.getMeasuredWidth(), x91Var.getBackgroundSizeY());
                    }
                }
                k97 k97Var = q97Var.e;
                if (k97Var != null) {
                    k97Var.v();
                    return;
                }
                return;
            case 27:
                ((ua7) obj).K.invalidate();
                return;
            case 28:
                db7 db7Var = (db7) obj;
                int K02 = db7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(db7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !db7Var.W && !db7Var.F && !db7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && db7Var.E) {
                    db7Var.h0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
