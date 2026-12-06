package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class lq2 extends ue9 {
    public final byte a;
    public final Object b;

    public lq2(Object obj, byte b) {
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
                qq2 qq2Var = (qq2) obj;
                if (i == 0) {
                    qq2Var.e = !qq2Var.d.canScrollVertically(-1);
                    qq2Var.d.canScrollVertically(1);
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
                    ul.v1(((m03) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                xy3 xy3Var = (xy3) obj;
                if (i == 0 && xy3Var.n >= 0.0f && !xy3Var.b.canScrollVertically(-1)) {
                    xy3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                v04 v04Var = (v04) obj;
                if (i == 1) {
                    z2 = true;
                }
                v04Var.d0 = z2;
                if (i != 0) {
                    v04Var.b0 = System.currentTimeMillis() - v04.g0;
                }
                v04Var.invalidate();
                return;
            case 14:
                if (i == 0) {
                    z05 z05Var = (z05) obj;
                    if (z05Var.i2) {
                        z05Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((t25) obj).g++;
                return;
            case 16:
                l55 l55Var = (l55) obj;
                if (i == 0) {
                    int M = ul.M(16.0f) + l55Var.p0().getBottom();
                    int i2 = (l55Var.w > 0.5f ? 1 : (l55Var.w == 0.5f ? 0 : -1));
                    ce9 ce9Var = l55Var.c;
                    if (i2 > 0) {
                        ce9Var.A0(0, l55Var.r - M, null);
                        return;
                    }
                    if (ce9Var.getLayoutManager() != null) {
                        view = l55Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (l55Var.q0() + view.getTop() < 0.0f) {
                            l55Var.c.A0(0, Math.round(l55Var.q0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                mg5 mg5Var = (mg5) obj;
                if (i == 0) {
                    float f = mg5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = mg5.n1(mg5Var).getBottom();
                        pe9 layoutManager = mg5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            mg5Var.N.A0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (mg5Var.N.getLayoutManager() != null) {
                            view2 = mg5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            mg5Var.N.A0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                ah5 ah5Var = (ah5) obj;
                if (i == 1) {
                    ah5Var.f.r.m();
                    ul.v1(ah5Var.f.r);
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    ul.v1(((gh5) obj).c);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    ul.v1(((wh5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 22:
                rw5 rw5Var = (rw5) obj;
                if (i == 1 && rw5.Z(rw5Var).N) {
                    ul.v1(rw5.a0(rw5Var).getSearchField());
                    return;
                }
                return;
            case 23:
                if (i == 1) {
                    ul.v1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 25:
                p67 p67Var = (p67) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                p67Var.g3 = z;
                if (i == 1) {
                    z2 = true;
                }
                p67Var.h3 = z2;
                return;
            case 28:
                return;
            case 29:
                if (i == 1) {
                    ul.v1(((in7) obj).P1.getEditText());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bz3 bz3Var;
        int i3;
        bz3 bz3Var2;
        qi4 qi4Var;
        tv3 tv3Var;
        int i4;
        at3 at3Var;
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
                sq2 sq2Var = (sq2) obj;
                if (sq2Var.w1.J1) {
                    ul.v1(sq2Var.u1.r);
                    return;
                }
                return;
            case 1:
                sq2 sq2Var2 = ((qq2) obj).f;
                int i9 = sq2.L1;
                sq2Var2.b.invalidate();
                return;
            case 2:
                mq2 mq2Var = (mq2) obj;
                mq2Var.n.C1.b(mq2Var.d);
                return;
            case 3:
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                return;
            case 4:
                ((t03) obj).U0();
                return;
            case 5:
                hh3 hh3Var = (hh3) obj;
                lz0 lz0Var = hh3Var.p1;
                if (lz0Var != null) {
                    wp7 wp7Var = lz0Var.V;
                    if (wp7Var != null && wp7Var.getTop() == lz0Var.a0) {
                        z = true;
                    }
                    hh3Var.r1 = !z;
                    lz0Var.invalidate();
                    return;
                }
                return;
            case 6:
                mk3 mk3Var = (mk3) obj;
                mk3Var.invalidate();
                mk3Var.c();
                uk5 uk5Var = mk3Var.K;
                if (uk5Var != null) {
                    uk5Var.f(true);
                    return;
                }
                return;
            case 7:
                ry3 ry3Var = (ry3) obj;
                py3 py3Var = ry3Var.c;
                iz3 iz3Var = ry3Var.r;
                int i10 = iz3.y1;
                iz3Var.b.invalidate();
                if (iz3Var.d && ry3Var.b.J1 && (bz3Var = ry3Var.d) != null && bz3Var.e != null) {
                    iz3Var.B0();
                }
                if (ry3Var.e.L0() + 7 >= py3Var.b() - 1) {
                    py3Var.F();
                    return;
                }
                return;
            case 8:
                xy3 xy3Var = (xy3) obj;
                wy3 wy3Var = xy3Var.c;
                ny3 ny3Var = xy3Var.b;
                iz3 iz3Var2 = xy3Var.s;
                int i11 = iz3.y1;
                iz3Var2.b.invalidate();
                if (xy3Var.n < 0.0f) {
                    i3 = xy3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < ny3Var.getChildCount()) {
                            View childAt = ny3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > xy3Var.n + ny3Var.getPaddingTop()) {
                                ny3Var.getClass();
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
                int size = wy3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = wy3Var.E.keyAt(size);
                        int valueAt = wy3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    xy3Var.e.j(i5, true);
                }
                if (iz3Var2.d && ny3Var.J1 && (bz3Var2 = xy3Var.f) != null && bz3Var2.e != null) {
                    iz3Var2.B0();
                    return;
                }
                return;
            case 9:
                t04 t04Var = (t04) obj;
                l04 l04Var = t04Var.l1;
                if (l04Var != null && t04Var.m1.J1 && l04Var.x) {
                    l04Var.x = false;
                    l04Var.invalidate();
                    return;
                }
                return;
            case 10:
                v04 v04Var = (v04) obj;
                if (i2 != 0) {
                    v04Var.b0 = System.currentTimeMillis() - v04.g0;
                    v04Var.invalidate();
                    return;
                }
                return;
            case 11:
                vi4 vi4Var = (vi4) obj;
                if (vi4Var.a.J1 && (qi4Var = vi4Var.L) != null && (tv3Var = qi4Var.b) != null) {
                    if (tv3Var.e) {
                        tv3Var.m(true);
                        return;
                    } else {
                        tv3Var.l();
                        return;
                    }
                }
                return;
            case 12:
                nj4 nj4Var = (nj4) obj;
                nj4Var.G.invalidate();
                nj4Var.invalidate();
                return;
            case 13:
                ((ik4) obj).A0();
                return;
            case 14:
                z05 z05Var = (z05) obj;
                z05Var.e1();
                if (z05Var.j1.J1 && !z05Var.i2) {
                    ul.v1(z05Var.b);
                    return;
                }
                return;
            case 15:
                ((t25) obj).h(i, i2);
                return;
            case 16:
                ((l55) obj).s.invalidate();
                return;
            case 17:
                mg5 mg5Var = (mg5) obj;
                wi1 wi1Var = mg5Var.A0;
                if (wi1Var == null) {
                    wi1Var = (wi1) mg5Var.C0(mg5Var.a0);
                    mg5Var.A0 = wi1Var;
                }
                int measuredHeight = wi1Var.getMeasuredHeight() - mg5.m1(mg5Var).getMeasuredHeight();
                float top = mg5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                mg5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(mg5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                mg5Var.A0.b.setAlpha(ul.T1(1.0f, 0.0f, min));
                mg5Var.A0.f.setAlpha(ul.T1(1.0f, 0.0f, min));
                mg5Var.A0.c.setAlpha(ul.T1(0.0f, 1.0f, min2));
                int i12 = (mg5Var.B0 > 1.0f ? 1 : (mg5Var.B0 == 1.0f ? 0 : -1));
                wi1 wi1Var2 = mg5Var.A0;
                if (i12 >= 0) {
                    wi1Var2.setTranslationY(top - f);
                    return;
                } else {
                    wi1Var2.setTranslationY(0.0f);
                    return;
                }
            case 18:
                ah5 ah5Var = (ah5) obj;
                int K0 = ah5Var.r.K0();
                View childAt2 = ah5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((in0) ah5Var.e.c).a((K0 != 0 || i4 < ah5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (at3Var = ah5Var.q0) != null) {
                    at3Var.f(i, i2);
                    ah5Var.g0();
                    return;
                }
                return;
            case 21:
                xk5 xk5Var = (xk5) obj;
                if (xk5Var.a.J1) {
                    ul.v1(xk5Var.fragmentView);
                    return;
                }
                return;
            case 24:
                l96 l96Var = (l96) recyclerView.getLayoutManager();
                t57 t57Var = (t57) obj;
                k57 k57Var = t57Var.C;
                if (t57Var.x && !t57Var.w && l96Var != null) {
                    if (t57Var.f.b() - l96Var.M0() < 10) {
                        ul.r(k57Var);
                        ul.e3(k57Var);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                p67 p67Var = (p67) obj;
                pe9 layoutManager = p67Var.getLayoutManager();
                q67 q67Var = p67Var.k3;
                j67 j67Var = q67Var.d;
                if (layoutManager == j67Var) {
                    M0 = j67Var.M0();
                } else {
                    M0 = q67Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    g67 g67Var = q67Var.f;
                    if (M0 > g67Var.N0 - 5 && g67Var.v0 == 0 && (str = g67Var.t0) != null && str.length() != 0 && (user = g67Var.x0) != null && (str2 = g67Var.s0) != null) {
                        g67Var.T(true, user, str2, g67Var.t0);
                    }
                }
                p67Var.canScrollVertically(1);
                q67Var.n(!p67Var.canScrollVertically(-1));
                q67Var.b();
                return;
            case 26:
                ga7 ga7Var = (ga7) obj;
                ca1 ca1Var = ga7Var.b;
                xu xuVar = ga7Var.f;
                for (int i13 = 0; i13 < xuVar.getChildCount(); i13++) {
                    View childAt3 = xuVar.getChildAt(i13);
                    if (childAt3 instanceof qd2) {
                        ((qd2) childAt3).y3(ca1Var.getMeasuredWidth(), ca1Var.getBackgroundSizeY());
                    }
                }
                aa7 aa7Var = ga7Var.e;
                if (aa7Var != null) {
                    aa7Var.v();
                    return;
                }
                return;
            case 27:
                ((kb7) obj).K.invalidate();
                return;
            case 28:
                tb7 tb7Var = (tb7) obj;
                int K02 = tb7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(tb7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !tb7Var.W && !tb7Var.F && !tb7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && tb7Var.E) {
                    tb7Var.h0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
