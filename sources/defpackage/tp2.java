package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class tp2 extends pc9 {
    public final byte a;
    public final Object b;

    public tp2(Object obj, byte b) {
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
                yp2 yp2Var = (yp2) obj;
                if (i == 0) {
                    yp2Var.e = !yp2Var.d.canScrollVertically(-1);
                    yp2Var.d.canScrollVertically(1);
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
                    gl.u1(((oz2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                xx3 xx3Var = (xx3) obj;
                if (i == 0 && xx3Var.n >= 0.0f && !xx3Var.b.canScrollVertically(-1)) {
                    xx3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                vz3 vz3Var = (vz3) obj;
                if (i == 1) {
                    z2 = true;
                }
                vz3Var.d0 = z2;
                if (i != 0) {
                    vz3Var.b0 = System.currentTimeMillis() - vz3.g0;
                }
                vz3Var.invalidate();
                return;
            case 14:
                if (i == 0) {
                    pz4 pz4Var = (pz4) obj;
                    if (pz4Var.i2) {
                        pz4Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((j15) obj).g++;
                return;
            case 16:
                b45 b45Var = (b45) obj;
                if (i == 0) {
                    int M = gl.M(16.0f) + b45Var.p0().getBottom();
                    int i2 = (b45Var.w > 0.5f ? 1 : (b45Var.w == 0.5f ? 0 : -1));
                    ub9 ub9Var = b45Var.c;
                    if (i2 > 0) {
                        ub9Var.A0(0, b45Var.r - M, null);
                        return;
                    }
                    if (ub9Var.getLayoutManager() != null) {
                        view = b45Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (b45Var.q0() + view.getTop() < 0.0f) {
                            b45Var.c.A0(0, Math.round(b45Var.q0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                df5 df5Var = (df5) obj;
                if (i == 0) {
                    float f = df5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = df5.n1(df5Var).getBottom();
                        kc9 layoutManager = df5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            df5Var.N.A0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (df5Var.N.getLayoutManager() != null) {
                            view2 = df5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            df5Var.N.A0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                rf5 rf5Var = (rf5) obj;
                if (i == 1) {
                    rf5Var.f.r.m();
                    gl.u1(rf5Var.f.r);
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    gl.u1(((xf5) obj).c);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    gl.u1(((mg5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 22:
                iv5 iv5Var = (iv5) obj;
                if (i == 1 && iv5.Z(iv5Var).N) {
                    gl.u1(iv5.a0(iv5Var).getSearchField());
                    return;
                }
                return;
            case 23:
                if (i == 1) {
                    gl.u1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 25:
                e57 e57Var = (e57) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                e57Var.f3 = z;
                if (i == 1) {
                    z2 = true;
                }
                e57Var.g3 = z2;
                return;
            case 28:
                return;
            case 29:
                if (i == 1) {
                    gl.u1(((bm7) obj).P1.getEditText());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        by3 by3Var;
        int i3;
        by3 by3Var2;
        gh4 gh4Var;
        tu3 tu3Var;
        int i4;
        as3 as3Var;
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
                aq2 aq2Var = (aq2) obj;
                if (aq2Var.w1.J1) {
                    gl.u1(aq2Var.u1.r);
                    return;
                }
                return;
            case 1:
                aq2 aq2Var2 = ((yp2) obj).f;
                int i9 = aq2.L1;
                aq2Var2.b.invalidate();
                return;
            case 2:
                up2 up2Var = (up2) obj;
                up2Var.n.C1.b(up2Var.d);
                return;
            case 3:
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                return;
            case 4:
                ((vz2) obj).U0();
                return;
            case 5:
                ig3 ig3Var = (ig3) obj;
                ty0 ty0Var = ig3Var.p1;
                if (ty0Var != null) {
                    po7 po7Var = ty0Var.o0;
                    if (po7Var != null && po7Var.getTop() == ty0Var.q0) {
                        z = true;
                    }
                    ig3Var.r1 = !z;
                    ty0Var.invalidate();
                    return;
                }
                return;
            case 6:
                nj3 nj3Var = (nj3) obj;
                nj3Var.invalidate();
                nj3Var.c();
                kj5 kj5Var = nj3Var.K;
                if (kj5Var != null) {
                    kj5Var.f(true);
                    return;
                }
                return;
            case 7:
                rx3 rx3Var = (rx3) obj;
                px3 px3Var = rx3Var.c;
                iy3 iy3Var = rx3Var.r;
                int i10 = iy3.y1;
                iy3Var.b.invalidate();
                if (iy3Var.d && rx3Var.b.J1 && (by3Var = rx3Var.d) != null && by3Var.e != null) {
                    iy3Var.B0();
                }
                if (rx3Var.e.L0() + 7 >= px3Var.b() - 1) {
                    px3Var.F();
                    return;
                }
                return;
            case 8:
                xx3 xx3Var = (xx3) obj;
                wx3 wx3Var = xx3Var.c;
                nx3 nx3Var = xx3Var.b;
                iy3 iy3Var2 = xx3Var.s;
                int i11 = iy3.y1;
                iy3Var2.b.invalidate();
                if (xx3Var.n < 0.0f) {
                    i3 = xx3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < nx3Var.getChildCount()) {
                            View childAt = nx3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > xx3Var.n + nx3Var.getPaddingTop()) {
                                nx3Var.getClass();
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
                int size = wx3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = wx3Var.E.keyAt(size);
                        int valueAt = wx3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    xx3Var.e.j(i5, true);
                }
                if (iy3Var2.d && nx3Var.J1 && (by3Var2 = xx3Var.f) != null && by3Var2.e != null) {
                    iy3Var2.B0();
                    return;
                }
                return;
            case 9:
                tz3 tz3Var = (tz3) obj;
                lz3 lz3Var = tz3Var.l1;
                if (lz3Var != null && tz3Var.m1.J1 && lz3Var.x) {
                    lz3Var.x = false;
                    lz3Var.invalidate();
                    return;
                }
                return;
            case 10:
                vz3 vz3Var = (vz3) obj;
                if (i2 != 0) {
                    vz3Var.b0 = System.currentTimeMillis() - vz3.g0;
                    vz3Var.invalidate();
                    return;
                }
                return;
            case 11:
                lh4 lh4Var = (lh4) obj;
                if (lh4Var.a.J1 && (gh4Var = lh4Var.L) != null && (tu3Var = gh4Var.b) != null) {
                    if (tu3Var.e) {
                        tu3Var.m(true);
                        return;
                    } else {
                        tu3Var.l();
                        return;
                    }
                }
                return;
            case 12:
                fi4 fi4Var = (fi4) obj;
                fi4Var.G.invalidate();
                fi4Var.invalidate();
                return;
            case 13:
                ((bj4) obj).A0();
                return;
            case 14:
                pz4 pz4Var = (pz4) obj;
                pz4Var.e1();
                if (pz4Var.j1.J1 && !pz4Var.i2) {
                    gl.u1(pz4Var.b);
                    return;
                }
                return;
            case 15:
                ((j15) obj).h(i, i2);
                return;
            case 16:
                ((b45) obj).s.invalidate();
                return;
            case 17:
                df5 df5Var = (df5) obj;
                di1 di1Var = df5Var.A0;
                if (di1Var == null) {
                    di1Var = (di1) df5Var.C0(df5Var.a0);
                    df5Var.A0 = di1Var;
                }
                int measuredHeight = di1Var.getMeasuredHeight() - df5.m1(df5Var).getMeasuredHeight();
                float top = df5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                df5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(df5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                df5Var.A0.b.setAlpha(gl.S1(1.0f, 0.0f, min));
                df5Var.A0.f.setAlpha(gl.S1(1.0f, 0.0f, min));
                df5Var.A0.c.setAlpha(gl.S1(0.0f, 1.0f, min2));
                int i12 = (df5Var.B0 > 1.0f ? 1 : (df5Var.B0 == 1.0f ? 0 : -1));
                di1 di1Var2 = df5Var.A0;
                if (i12 >= 0) {
                    di1Var2.setTranslationY(top - f);
                    return;
                } else {
                    di1Var2.setTranslationY(0.0f);
                    return;
                }
            case 18:
                rf5 rf5Var = (rf5) obj;
                int K0 = rf5Var.r.K0();
                View childAt2 = rf5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((qm0) rf5Var.e.c).a((K0 != 0 || i4 < rf5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = rf5Var.q0) != null) {
                    as3Var.f(i, i2);
                    rf5Var.g0();
                    return;
                }
                return;
            case 21:
                nj5 nj5Var = (nj5) obj;
                if (nj5Var.a.J1) {
                    gl.u1(nj5Var.fragmentView);
                    return;
                }
                return;
            case 24:
                a86 a86Var = (a86) recyclerView.getLayoutManager();
                i47 i47Var = (i47) obj;
                z37 z37Var = i47Var.C;
                if (i47Var.x && !i47Var.w && a86Var != null) {
                    if (i47Var.f.b() - a86Var.M0() < 10) {
                        gl.r(z37Var);
                        gl.d3(z37Var);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                e57 e57Var = (e57) obj;
                kc9 layoutManager = e57Var.getLayoutManager();
                f57 f57Var = e57Var.j3;
                y47 y47Var = f57Var.d;
                if (layoutManager == y47Var) {
                    M0 = y47Var.M0();
                } else {
                    M0 = f57Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    v47 v47Var = f57Var.f;
                    if (M0 > v47Var.N0 - 5 && v47Var.v0 == 0 && (str = v47Var.t0) != null && str.length() != 0 && (user = v47Var.x0) != null && (str2 = v47Var.s0) != null) {
                        v47Var.T(true, user, str2, v47Var.t0);
                    }
                }
                e57Var.canScrollVertically(1);
                f57Var.n(!e57Var.canScrollVertically(-1));
                f57Var.b();
                return;
            case 26:
                v87 v87Var = (v87) obj;
                k91 k91Var = v87Var.b;
                eu euVar = v87Var.f;
                for (int i13 = 0; i13 < euVar.getChildCount(); i13++) {
                    View childAt3 = euVar.getChildAt(i13);
                    if (childAt3 instanceof yc2) {
                        ((yc2) childAt3).B3(k91Var.getMeasuredWidth(), k91Var.getBackgroundSizeY());
                    }
                }
                p87 p87Var = v87Var.e;
                if (p87Var != null) {
                    p87Var.v();
                    return;
                }
                return;
            case 27:
                ((z97) obj).K.invalidate();
                return;
            case 28:
                ia7 ia7Var = (ia7) obj;
                int K02 = ia7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(ia7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !ia7Var.W && !ia7Var.F && !ia7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && ia7Var.E) {
                    ia7Var.h0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
