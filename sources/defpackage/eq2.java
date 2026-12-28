package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LanguageSelectActivity;
public final class eq2 extends ag9 {
    public final byte a;
    public final Object b;

    public eq2(Object obj, byte b) {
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
                rq2 rq2Var = (rq2) obj;
                if (i == 0) {
                    rq2Var.e = !rq2Var.d.canScrollVertically(-1);
                    rq2Var.d.canScrollVertically(1);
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
                    nm.x1(((f03) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                k04 k04Var = (k04) obj;
                if (i == 0 && k04Var.n >= 0.0f && !k04Var.b.canScrollVertically(-1)) {
                    k04Var.n = -1.0f;
                    return;
                }
                return;
            case 11:
                g24 g24Var = (g24) obj;
                if (i == 1) {
                    z2 = true;
                }
                g24Var.g0 = z2;
                if (i != 0) {
                    g24Var.e0 = System.currentTimeMillis() - g24.j0;
                }
                g24Var.invalidate();
                return;
            case 16:
                if (i == 0) {
                    z35 z35Var = (z35) obj;
                    if (z35Var.l2) {
                        z35Var.l2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((c65) obj).g++;
                return;
            case 18:
                y85 y85Var = (y85) obj;
                if (i == 0) {
                    int M = nm.M(16.0f) + y85Var.x0().getBottom();
                    int i2 = (y85Var.w > 0.5f ? 1 : (y85Var.w == 0.5f ? 0 : -1));
                    kf9 kf9Var = y85Var.c;
                    if (i2 > 0) {
                        kf9Var.C0(0, y85Var.r - M, null);
                        return;
                    }
                    if (kf9Var.getLayoutManager() != null) {
                        view = y85Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (y85Var.y0() + view.getTop() < 0.0f) {
                            y85Var.c.C0(0, Math.round(y85Var.y0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 19:
                wi5 wi5Var = (wi5) obj;
                if (i == 0) {
                    float f = wi5Var.E0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = wi5.v1(wi5Var).getBottom();
                        vf9 layoutManager = wi5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            wi5Var.Q.C0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (wi5Var.Q.getLayoutManager() != null) {
                            view2 = wi5Var.Q.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            wi5Var.Q.C0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 20:
                jj5 jj5Var = (jj5) obj;
                if (i == 1) {
                    jj5Var.f.r.m();
                    nm.x1(jj5Var.f.r);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    nm.x1(((nj5) obj).c);
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    nm.x1(((ck5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 24:
                kz5 kz5Var = (kz5) obj;
                if (i == 1 && kz5.h0(kz5Var).Q) {
                    nm.x1(kz5.i0(kz5Var).getSearchField());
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
                e87 e87Var = (e87) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                e87Var.i3 = z;
                if (i == 1) {
                    z2 = true;
                }
                e87Var.j3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o04 o04Var;
        int i3;
        o04 o04Var2;
        ck4 ck4Var;
        ax3 ax3Var;
        int i4;
        iu3 iu3Var;
        int M0;
        String str;
        qzc qzcVar;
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
                fq2 fq2Var = (fq2) obj;
                fq2Var.w.b(fq2Var.d);
                return;
            case 1:
                tq2 tq2Var = (tq2) obj;
                if (tq2Var.z1.M1) {
                    nm.x1(tq2Var.x1.r);
                    return;
                }
                return;
            case 2:
                tq2 tq2Var2 = ((rq2) obj).f;
                int i8 = tq2.O1;
                tq2Var2.b.invalidate();
                return;
            case 3:
                nq2 nq2Var = (nq2) obj;
                nq2Var.n.F1.b(nq2Var.d);
                return;
            case 4:
            case 21:
            case 22:
            case 24:
            case 26:
            default:
                return;
            case 5:
                ((m03) obj).V0();
                return;
            case 6:
                ni3 ni3Var = (ni3) obj;
                yz0 yz0Var = ni3Var.s1;
                if (yz0Var != null) {
                    yr7 yr7Var = yz0Var.c0;
                    if (yr7Var != null && yr7Var.getTop() == yz0Var.e0) {
                        z = true;
                    }
                    ni3Var.u1 = !z;
                    yz0Var.invalidate();
                    return;
                }
                return;
            case 7:
                ql3 ql3Var = (ql3) obj;
                ql3Var.invalidate();
                ql3Var.c();
                ym5 ym5Var = ql3Var.N;
                if (ym5Var != null) {
                    ym5Var.f(true);
                    return;
                }
                return;
            case 8:
                e04 e04Var = (e04) obj;
                c04 c04Var = e04Var.c;
                v04 v04Var = e04Var.r;
                int i9 = v04.B1;
                v04Var.b.invalidate();
                if (v04Var.d && e04Var.b.M1 && (o04Var = e04Var.d) != null && o04Var.e != null) {
                    v04Var.C0();
                }
                if (e04Var.e.L0() + 7 >= c04Var.b() - 1) {
                    c04Var.F();
                    return;
                }
                return;
            case 9:
                k04 k04Var = (k04) obj;
                j04 j04Var = k04Var.c;
                a04 a04Var = k04Var.b;
                v04 v04Var2 = k04Var.s;
                int i10 = v04.B1;
                v04Var2.b.invalidate();
                if (k04Var.n < 0.0f) {
                    i3 = k04Var.d.H0();
                } else {
                    while (true) {
                        if (i7 < a04Var.getChildCount()) {
                            View childAt = a04Var.getChildAt(i7);
                            if (childAt.getY() + childAt.getHeight() > k04Var.n + a04Var.getPaddingTop()) {
                                a04Var.getClass();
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
                int size = j04Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = j04Var.H.keyAt(size);
                        int valueAt = j04Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    k04Var.e.j(i5, true);
                }
                if (v04Var2.d && a04Var.M1 && (o04Var2 = k04Var.f) != null && o04Var2.e != null) {
                    v04Var2.C0();
                    return;
                }
                return;
            case 10:
                e24 e24Var = (e24) obj;
                w14 w14Var = e24Var.o1;
                if (w14Var != null && e24Var.p1.M1 && w14Var.s) {
                    w14Var.s = false;
                    w14Var.invalidate();
                    return;
                }
                return;
            case 11:
                g24 g24Var = (g24) obj;
                if (i2 != 0) {
                    g24Var.e0 = System.currentTimeMillis() - g24.j0;
                    g24Var.invalidate();
                    return;
                }
                return;
            case 12:
                hk4 hk4Var = (hk4) obj;
                if (hk4Var.a.M1 && (ck4Var = hk4Var.O) != null && (ax3Var = ck4Var.b) != null) {
                    if (ax3Var.e) {
                        ax3Var.m(true);
                        return;
                    } else {
                        ax3Var.l();
                        return;
                    }
                }
                return;
            case 13:
                bl4 bl4Var = (bl4) obj;
                bl4Var.J.invalidate();
                bl4Var.invalidate();
                return;
            case 14:
                ((wl4) obj).B0();
                return;
            case 15:
                ((b25) obj).G0();
                return;
            case 16:
                z35 z35Var = (z35) obj;
                z35Var.g1();
                if (z35Var.m1.M1 && !z35Var.l2) {
                    nm.x1(z35Var.b);
                    return;
                }
                return;
            case 17:
                ((c65) obj).h(i, i2);
                return;
            case 18:
                ((y85) obj).s.invalidate();
                return;
            case 19:
                wi5 wi5Var = (wi5) obj;
                cj1 cj1Var = wi5Var.D0;
                if (cj1Var == null) {
                    cj1Var = (cj1) wi5Var.K0(wi5Var.d0);
                    wi5Var.D0 = cj1Var;
                }
                int measuredHeight = cj1Var.getMeasuredHeight() - wi5.u1(wi5Var).getMeasuredHeight();
                float top = wi5Var.D0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                wi5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(wi5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                wi5Var.D0.b.setAlpha(nm.V1(1.0f, 0.0f, min));
                wi5Var.D0.f.setAlpha(nm.V1(1.0f, 0.0f, min));
                wi5Var.D0.c.setAlpha(nm.V1(0.0f, 1.0f, min2));
                int i11 = (wi5Var.E0 > 1.0f ? 1 : (wi5Var.E0 == 1.0f ? 0 : -1));
                cj1 cj1Var2 = wi5Var.D0;
                if (i11 >= 0) {
                    cj1Var2.setTranslationY(top - f);
                    return;
                } else {
                    cj1Var2.setTranslationY(0.0f);
                    return;
                }
            case 20:
                jj5 jj5Var = (jj5) obj;
                int K0 = jj5Var.r.K0();
                View childAt2 = jj5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((fo0) jj5Var.e.c).a((K0 != 0 || i4 < jj5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (iu3Var = jj5Var.t0) != null) {
                    iu3Var.f(i, i2);
                    jj5Var.o0();
                    return;
                }
                return;
            case 23:
                bn5 bn5Var = (bn5) obj;
                if (bn5Var.a.M1) {
                    nm.x1(bn5Var.fragmentView);
                    return;
                }
                return;
            case 25:
                ((y26) obj).D0();
                return;
            case 27:
                tb6 tb6Var = (tb6) recyclerView.getLayoutManager();
                k77 k77Var = (k77) obj;
                b77 b77Var = k77Var.C;
                if (k77Var.x && !k77Var.w && tb6Var != null) {
                    if (k77Var.f.b() - tb6Var.M0() < 10) {
                        nm.r(b77Var);
                        nm.h3(b77Var);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                e87 e87Var = (e87) obj;
                vf9 layoutManager = e87Var.getLayoutManager();
                f87 f87Var = e87Var.m3;
                a87 a87Var = f87Var.d;
                if (layoutManager == a87Var) {
                    M0 = a87Var.M0();
                } else {
                    M0 = f87Var.c.M0();
                }
                if (M0 != -1) {
                    i6 = M0;
                }
                if (i6 > 0) {
                    x77 x77Var = f87Var.f;
                    if (M0 > x77Var.Q0 - 5 && x77Var.y0 == 0 && (str = x77Var.w0) != null && str.length() != 0 && (qzcVar = x77Var.A0) != null && (str2 = x77Var.v0) != null) {
                        x77Var.T(true, qzcVar, str2, x77Var.w0);
                    }
                }
                e87Var.canScrollVertically(1);
                f87Var.n(!e87Var.canScrollVertically(-1));
                f87Var.b();
                return;
            case 29:
                qb7 qb7Var = (qb7) obj;
                pa1 pa1Var = qb7Var.b;
                ov ovVar = qb7Var.f;
                for (int i12 = 0; i12 < ovVar.getChildCount(); i12++) {
                    View childAt3 = ovVar.getChildAt(i12);
                    if (childAt3 instanceof od2) {
                        ((od2) childAt3).P3(pa1Var.getMeasuredWidth(), pa1Var.getBackgroundSizeY());
                    }
                }
                lb7 lb7Var = qb7Var.e;
                if (lb7Var != null) {
                    lb7Var.v();
                    return;
                }
                return;
        }
    }
}
