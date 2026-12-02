package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class gq2 extends fd9 {
    public final byte a;
    public final Object b;

    public gq2(Object obj, byte b) {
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
                lq2 lq2Var = (lq2) obj;
                if (i == 0) {
                    lq2Var.e = !lq2Var.d.canScrollVertically(-1);
                    lq2Var.d.canScrollVertically(1);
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
                    ol.u1(((h03) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                ry3 ry3Var = (ry3) obj;
                if (i == 0 && ry3Var.n >= 0.0f && !ry3Var.b.canScrollVertically(-1)) {
                    ry3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                q04 q04Var = (q04) obj;
                if (i == 1) {
                    z2 = true;
                }
                q04Var.d0 = z2;
                if (i != 0) {
                    q04Var.b0 = System.currentTimeMillis() - q04.g0;
                }
                q04Var.invalidate();
                return;
            case 14:
                if (i == 0) {
                    k05 k05Var = (k05) obj;
                    if (k05Var.i2) {
                        k05Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((e25) obj).g++;
                return;
            case 16:
                w45 w45Var = (w45) obj;
                if (i == 0) {
                    int M = ol.M(16.0f) + w45Var.p0().getBottom();
                    int i2 = (w45Var.w > 0.5f ? 1 : (w45Var.w == 0.5f ? 0 : -1));
                    mc9 mc9Var = w45Var.c;
                    if (i2 > 0) {
                        mc9Var.A0(0, w45Var.r - M, null);
                        return;
                    }
                    if (mc9Var.getLayoutManager() != null) {
                        view = w45Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (w45Var.q0() + view.getTop() < 0.0f) {
                            w45Var.c.A0(0, Math.round(w45Var.q0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                yf5 yf5Var = (yf5) obj;
                if (i == 0) {
                    float f = yf5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = yf5.n1(yf5Var).getBottom();
                        ad9 layoutManager = yf5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            yf5Var.N.A0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (yf5Var.N.getLayoutManager() != null) {
                            view2 = yf5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            yf5Var.N.A0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                mg5 mg5Var = (mg5) obj;
                if (i == 1) {
                    mg5Var.f.r.m();
                    ol.u1(mg5Var.f.r);
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    ol.u1(((sg5) obj).c);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    ol.u1(((hh5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 22:
                dw5 dw5Var = (dw5) obj;
                if (i == 1 && dw5.Z(dw5Var).N) {
                    ol.u1(dw5.a0(dw5Var).getSearchField());
                    return;
                }
                return;
            case 23:
                if (i == 1) {
                    ol.u1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 25:
                y57 y57Var = (y57) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                y57Var.f3 = z;
                if (i == 1) {
                    z2 = true;
                }
                y57Var.g3 = z2;
                return;
            case 28:
                return;
            case 29:
                if (i == 1) {
                    ol.u1(((rm7) obj).P1.getEditText());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vy3 vy3Var;
        int i3;
        vy3 vy3Var2;
        ci4 ci4Var;
        nv3 nv3Var;
        int i4;
        us3 us3Var;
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
                nq2 nq2Var = (nq2) obj;
                if (nq2Var.w1.J1) {
                    ol.u1(nq2Var.u1.r);
                    return;
                }
                return;
            case 1:
                nq2 nq2Var2 = ((lq2) obj).f;
                int i9 = nq2.L1;
                nq2Var2.b.invalidate();
                return;
            case 2:
                hq2 hq2Var = (hq2) obj;
                hq2Var.n.C1.b(hq2Var.d);
                return;
            case 3:
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                return;
            case 4:
                ((o03) obj).U0();
                return;
            case 5:
                bh3 bh3Var = (bh3) obj;
                fz0 fz0Var = bh3Var.p1;
                if (fz0Var != null) {
                    fp7 fp7Var = fz0Var.s0;
                    if (fp7Var != null && fp7Var.getTop() == fz0Var.u0) {
                        z = true;
                    }
                    bh3Var.r1 = !z;
                    fz0Var.invalidate();
                    return;
                }
                return;
            case 6:
                gk3 gk3Var = (gk3) obj;
                gk3Var.invalidate();
                gk3Var.c();
                fk5 fk5Var = gk3Var.K;
                if (fk5Var != null) {
                    fk5Var.f(true);
                    return;
                }
                return;
            case 7:
                ly3 ly3Var = (ly3) obj;
                jy3 jy3Var = ly3Var.c;
                cz3 cz3Var = ly3Var.r;
                int i10 = cz3.y1;
                cz3Var.b.invalidate();
                if (cz3Var.d && ly3Var.b.J1 && (vy3Var = ly3Var.d) != null && vy3Var.e != null) {
                    cz3Var.B0();
                }
                if (ly3Var.e.L0() + 7 >= jy3Var.b() - 1) {
                    jy3Var.F();
                    return;
                }
                return;
            case 8:
                ry3 ry3Var = (ry3) obj;
                qy3 qy3Var = ry3Var.c;
                hy3 hy3Var = ry3Var.b;
                cz3 cz3Var2 = ry3Var.s;
                int i11 = cz3.y1;
                cz3Var2.b.invalidate();
                if (ry3Var.n < 0.0f) {
                    i3 = ry3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < hy3Var.getChildCount()) {
                            View childAt = hy3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > ry3Var.n + hy3Var.getPaddingTop()) {
                                hy3Var.getClass();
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
                int size = qy3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = qy3Var.E.keyAt(size);
                        int valueAt = qy3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    ry3Var.e.j(i5, true);
                }
                if (cz3Var2.d && hy3Var.J1 && (vy3Var2 = ry3Var.f) != null && vy3Var2.e != null) {
                    cz3Var2.B0();
                    return;
                }
                return;
            case 9:
                o04 o04Var = (o04) obj;
                g04 g04Var = o04Var.l1;
                if (g04Var != null && o04Var.m1.J1 && g04Var.x) {
                    g04Var.x = false;
                    g04Var.invalidate();
                    return;
                }
                return;
            case 10:
                q04 q04Var = (q04) obj;
                if (i2 != 0) {
                    q04Var.b0 = System.currentTimeMillis() - q04.g0;
                    q04Var.invalidate();
                    return;
                }
                return;
            case 11:
                hi4 hi4Var = (hi4) obj;
                if (hi4Var.a.J1 && (ci4Var = hi4Var.L) != null && (nv3Var = ci4Var.b) != null) {
                    if (nv3Var.e) {
                        nv3Var.m(true);
                        return;
                    } else {
                        nv3Var.l();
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
                k05 k05Var = (k05) obj;
                k05Var.e1();
                if (k05Var.j1.J1 && !k05Var.i2) {
                    ol.u1(k05Var.b);
                    return;
                }
                return;
            case 15:
                ((e25) obj).h(i, i2);
                return;
            case 16:
                ((w45) obj).s.invalidate();
                return;
            case 17:
                yf5 yf5Var = (yf5) obj;
                qi1 qi1Var = yf5Var.A0;
                if (qi1Var == null) {
                    qi1Var = (qi1) yf5Var.C0(yf5Var.a0);
                    yf5Var.A0 = qi1Var;
                }
                int measuredHeight = qi1Var.getMeasuredHeight() - yf5.m1(yf5Var).getMeasuredHeight();
                float top = yf5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                yf5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(yf5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                yf5Var.A0.b.setAlpha(ol.S1(1.0f, 0.0f, min));
                yf5Var.A0.f.setAlpha(ol.S1(1.0f, 0.0f, min));
                yf5Var.A0.c.setAlpha(ol.S1(0.0f, 1.0f, min2));
                int i12 = (yf5Var.B0 > 1.0f ? 1 : (yf5Var.B0 == 1.0f ? 0 : -1));
                qi1 qi1Var2 = yf5Var.A0;
                if (i12 >= 0) {
                    qi1Var2.setTranslationY(top - f);
                    return;
                } else {
                    qi1Var2.setTranslationY(0.0f);
                    return;
                }
            case 18:
                mg5 mg5Var = (mg5) obj;
                int K0 = mg5Var.r.K0();
                View childAt2 = mg5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((cn0) mg5Var.e.c).a((K0 != 0 || i4 < mg5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (us3Var = mg5Var.q0) != null) {
                    us3Var.f(i, i2);
                    mg5Var.g0();
                    return;
                }
                return;
            case 21:
                ik5 ik5Var = (ik5) obj;
                if (ik5Var.a.J1) {
                    ol.u1(ik5Var.fragmentView);
                    return;
                }
                return;
            case 24:
                v86 v86Var = (v86) recyclerView.getLayoutManager();
                c57 c57Var = (c57) obj;
                t47 t47Var = c57Var.C;
                if (c57Var.x && !c57Var.w && v86Var != null) {
                    if (c57Var.f.b() - v86Var.M0() < 10) {
                        ol.r(t47Var);
                        ol.d3(t47Var);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                y57 y57Var = (y57) obj;
                ad9 layoutManager = y57Var.getLayoutManager();
                z57 z57Var = y57Var.j3;
                s57 s57Var = z57Var.d;
                if (layoutManager == s57Var) {
                    M0 = s57Var.M0();
                } else {
                    M0 = z57Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    p57 p57Var = z57Var.f;
                    if (M0 > p57Var.N0 - 5 && p57Var.v0 == 0 && (str = p57Var.t0) != null && str.length() != 0 && (user = p57Var.x0) != null && (str2 = p57Var.s0) != null) {
                        p57Var.T(true, user, str2, p57Var.t0);
                    }
                }
                y57Var.canScrollVertically(1);
                z57Var.n(!y57Var.canScrollVertically(-1));
                z57Var.b();
                return;
            case 26:
                p97 p97Var = (p97) obj;
                w91 w91Var = p97Var.b;
                ru ruVar = p97Var.f;
                for (int i13 = 0; i13 < ruVar.getChildCount(); i13++) {
                    View childAt3 = ruVar.getChildAt(i13);
                    if (childAt3 instanceof ld2) {
                        ((ld2) childAt3).B3(w91Var.getMeasuredWidth(), w91Var.getBackgroundSizeY());
                    }
                }
                j97 j97Var = p97Var.e;
                if (j97Var != null) {
                    j97Var.v();
                    return;
                }
                return;
            case 27:
                ((ta7) obj).K.invalidate();
                return;
            case 28:
                cb7 cb7Var = (cb7) obj;
                int K02 = cb7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(cb7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !cb7Var.W && !cb7Var.F && !cb7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && cb7Var.E) {
                    cb7Var.h0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
