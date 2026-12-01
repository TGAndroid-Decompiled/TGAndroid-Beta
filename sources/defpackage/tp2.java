package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class tp2 extends oc9 {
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
                yx3 yx3Var = (yx3) obj;
                if (i == 0 && yx3Var.n >= 0.0f && !yx3Var.b.canScrollVertically(-1)) {
                    yx3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                wz3 wz3Var = (wz3) obj;
                if (i == 1) {
                    z2 = true;
                }
                wz3Var.d0 = z2;
                if (i != 0) {
                    wz3Var.b0 = System.currentTimeMillis() - wz3.g0;
                }
                wz3Var.invalidate();
                return;
            case 14:
                if (i == 0) {
                    qz4 qz4Var = (qz4) obj;
                    if (qz4Var.i2) {
                        qz4Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((k15) obj).g++;
                return;
            case 16:
                c45 c45Var = (c45) obj;
                if (i == 0) {
                    int M = gl.M(16.0f) + c45Var.o0().getBottom();
                    int i2 = (c45Var.w > 0.5f ? 1 : (c45Var.w == 0.5f ? 0 : -1));
                    tb9 tb9Var = c45Var.c;
                    if (i2 > 0) {
                        tb9Var.A0(0, c45Var.r - M, null);
                        return;
                    }
                    if (tb9Var.getLayoutManager() != null) {
                        view = c45Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (c45Var.p0() + view.getTop() < 0.0f) {
                            c45Var.c.A0(0, Math.round(c45Var.p0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ef5 ef5Var = (ef5) obj;
                if (i == 0) {
                    float f = ef5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = ef5.m1(ef5Var).getBottom();
                        jc9 layoutManager = ef5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            ef5Var.N.A0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (ef5Var.N.getLayoutManager() != null) {
                            view2 = ef5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            ef5Var.N.A0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                sf5 sf5Var = (sf5) obj;
                if (i == 1) {
                    sf5Var.f.r.m();
                    gl.u1(sf5Var.f.r);
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    gl.u1(((yf5) obj).c);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    gl.u1(((ng5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 22:
                jv5 jv5Var = (jv5) obj;
                if (i == 1 && jv5.Y(jv5Var).N) {
                    gl.u1(jv5.Z(jv5Var).getSearchField());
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
                f57 f57Var = (f57) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                f57Var.f3 = z;
                if (i == 1) {
                    z2 = true;
                }
                f57Var.g3 = z2;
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
        cy3 cy3Var;
        int i3;
        cy3 cy3Var2;
        hh4 hh4Var;
        uu3 uu3Var;
        int i4;
        bs3 bs3Var;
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
                lj5 lj5Var = nj3Var.K;
                if (lj5Var != null) {
                    lj5Var.f(true);
                    return;
                }
                return;
            case 7:
                sx3 sx3Var = (sx3) obj;
                qx3 qx3Var = sx3Var.c;
                jy3 jy3Var = sx3Var.r;
                int i10 = jy3.y1;
                jy3Var.b.invalidate();
                if (jy3Var.d && sx3Var.b.J1 && (cy3Var = sx3Var.d) != null && cy3Var.e != null) {
                    jy3Var.B0();
                }
                if (sx3Var.e.L0() + 7 >= qx3Var.b() - 1) {
                    qx3Var.F();
                    return;
                }
                return;
            case 8:
                yx3 yx3Var = (yx3) obj;
                xx3 xx3Var = yx3Var.c;
                nx3 nx3Var = yx3Var.b;
                jy3 jy3Var2 = yx3Var.s;
                int i11 = jy3.y1;
                jy3Var2.b.invalidate();
                if (yx3Var.n < 0.0f) {
                    i3 = yx3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < nx3Var.getChildCount()) {
                            View childAt = nx3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > yx3Var.n + nx3Var.getPaddingTop()) {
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
                int size = xx3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = xx3Var.E.keyAt(size);
                        int valueAt = xx3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    yx3Var.e.j(i5, true);
                }
                if (jy3Var2.d && nx3Var.J1 && (cy3Var2 = yx3Var.f) != null && cy3Var2.e != null) {
                    jy3Var2.B0();
                    return;
                }
                return;
            case 9:
                uz3 uz3Var = (uz3) obj;
                mz3 mz3Var = uz3Var.l1;
                if (mz3Var != null && uz3Var.m1.J1 && mz3Var.x) {
                    mz3Var.x = false;
                    mz3Var.invalidate();
                    return;
                }
                return;
            case 10:
                wz3 wz3Var = (wz3) obj;
                if (i2 != 0) {
                    wz3Var.b0 = System.currentTimeMillis() - wz3.g0;
                    wz3Var.invalidate();
                    return;
                }
                return;
            case 11:
                mh4 mh4Var = (mh4) obj;
                if (mh4Var.a.J1 && (hh4Var = mh4Var.L) != null && (uu3Var = hh4Var.b) != null) {
                    if (uu3Var.e) {
                        uu3Var.m(true);
                        return;
                    } else {
                        uu3Var.l();
                        return;
                    }
                }
                return;
            case 12:
                gi4 gi4Var = (gi4) obj;
                gi4Var.G.invalidate();
                gi4Var.invalidate();
                return;
            case 13:
                ((cj4) obj).A0();
                return;
            case 14:
                qz4 qz4Var = (qz4) obj;
                qz4Var.e1();
                if (qz4Var.j1.J1 && !qz4Var.i2) {
                    gl.u1(qz4Var.b);
                    return;
                }
                return;
            case 15:
                ((k15) obj).h(i, i2);
                return;
            case 16:
                ((c45) obj).s.invalidate();
                return;
            case 17:
                ef5 ef5Var = (ef5) obj;
                di1 di1Var = ef5Var.A0;
                if (di1Var == null) {
                    di1Var = (di1) ef5Var.B0(ef5Var.a0);
                    ef5Var.A0 = di1Var;
                }
                int measuredHeight = di1Var.getMeasuredHeight() - ef5.l1(ef5Var).getMeasuredHeight();
                float top = ef5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                ef5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(ef5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                ef5Var.A0.b.setAlpha(gl.S1(1.0f, 0.0f, min));
                ef5Var.A0.f.setAlpha(gl.S1(1.0f, 0.0f, min));
                ef5Var.A0.c.setAlpha(gl.S1(0.0f, 1.0f, min2));
                int i12 = (ef5Var.B0 > 1.0f ? 1 : (ef5Var.B0 == 1.0f ? 0 : -1));
                di1 di1Var2 = ef5Var.A0;
                if (i12 >= 0) {
                    di1Var2.setTranslationY(top - f);
                    return;
                } else {
                    di1Var2.setTranslationY(0.0f);
                    return;
                }
            case 18:
                sf5 sf5Var = (sf5) obj;
                int K0 = sf5Var.r.K0();
                View childAt2 = sf5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((qm0) sf5Var.e.c).a((K0 != 0 || i4 < sf5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (bs3Var = sf5Var.q0) != null) {
                    bs3Var.f(i, i2);
                    sf5Var.f0();
                    return;
                }
                return;
            case 21:
                oj5 oj5Var = (oj5) obj;
                if (oj5Var.a.J1) {
                    gl.u1(oj5Var.fragmentView);
                    return;
                }
                return;
            case 24:
                b86 b86Var = (b86) recyclerView.getLayoutManager();
                j47 j47Var = (j47) obj;
                a47 a47Var = j47Var.C;
                if (j47Var.x && !j47Var.w && b86Var != null) {
                    if (j47Var.f.b() - b86Var.M0() < 10) {
                        gl.r(a47Var);
                        gl.d3(a47Var);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                f57 f57Var = (f57) obj;
                jc9 layoutManager = f57Var.getLayoutManager();
                g57 g57Var = f57Var.j3;
                z47 z47Var = g57Var.d;
                if (layoutManager == z47Var) {
                    M0 = z47Var.M0();
                } else {
                    M0 = g57Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    w47 w47Var = g57Var.f;
                    if (M0 > w47Var.N0 - 5 && w47Var.v0 == 0 && (str = w47Var.t0) != null && str.length() != 0 && (user = w47Var.x0) != null && (str2 = w47Var.s0) != null) {
                        w47Var.T(true, user, str2, w47Var.t0);
                    }
                }
                f57Var.canScrollVertically(1);
                g57Var.n(!f57Var.canScrollVertically(-1));
                g57Var.b();
                return;
            case 26:
                w87 w87Var = (w87) obj;
                k91 k91Var = w87Var.b;
                eu euVar = w87Var.f;
                for (int i13 = 0; i13 < euVar.getChildCount(); i13++) {
                    View childAt3 = euVar.getChildAt(i13);
                    if (childAt3 instanceof yc2) {
                        ((yc2) childAt3).B3(k91Var.getMeasuredWidth(), k91Var.getBackgroundSizeY());
                    }
                }
                q87 q87Var = w87Var.e;
                if (q87Var != null) {
                    q87Var.v();
                    return;
                }
                return;
            case 27:
                ((aa7) obj).K.invalidate();
                return;
            case 28:
                ja7 ja7Var = (ja7) obj;
                int K02 = ja7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(ja7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !ja7Var.W && !ja7Var.F && !ja7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && ja7Var.E) {
                    ja7Var.g0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
