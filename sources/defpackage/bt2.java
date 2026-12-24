package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class bt2 extends lp9 {
    public final byte a;
    public final Object b;

    public bt2(Object obj, byte b) {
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
                ot2 ot2Var = (ot2) obj;
                if (i == 0) {
                    ot2Var.e = !ot2Var.d.canScrollVertically(-1);
                    ot2Var.d.canScrollVertically(1);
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
            case 26:
            default:
                return;
            case 4:
                if (i == 1) {
                    cn.x1(((i33) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                s34 s34Var = (s34) obj;
                if (i == 0 && s34Var.n >= 0.0f && !s34Var.b.canScrollVertically(-1)) {
                    s34Var.n = -1.0f;
                    return;
                }
                return;
            case 11:
                q54 q54Var = (q54) obj;
                if (i == 1) {
                    z2 = true;
                }
                q54Var.g0 = z2;
                if (i != 0) {
                    q54Var.e0 = System.currentTimeMillis() - q54.j0;
                }
                q54Var.invalidate();
                return;
            case 16:
                if (i == 0) {
                    g85 g85Var = (g85) obj;
                    if (g85Var.l2) {
                        g85Var.l2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((ka5) obj).g++;
                return;
            case 18:
                hd5 hd5Var = (hd5) obj;
                if (i == 0) {
                    int M = cn.M(16.0f) + hd5Var.x0().getBottom();
                    int i2 = (hd5Var.w > 0.5f ? 1 : (hd5Var.w == 0.5f ? 0 : -1));
                    uo9 uo9Var = hd5Var.c;
                    if (i2 > 0) {
                        uo9Var.C0(0, hd5Var.r - M, null);
                        return;
                    }
                    if (uo9Var.getLayoutManager() != null) {
                        view = hd5Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (hd5Var.y0() + view.getTop() < 0.0f) {
                            hd5Var.c.C0(0, Math.round(hd5Var.y0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 19:
                qo5 qo5Var = (qo5) obj;
                if (i == 0) {
                    float f = qo5Var.E0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = qo5.v1(qo5Var).getBottom();
                        gp9 layoutManager = qo5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            qo5Var.Q.C0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (qo5Var.Q.getLayoutManager() != null) {
                            view2 = qo5Var.Q.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            qo5Var.Q.C0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 20:
                ep5 ep5Var = (ep5) obj;
                if (i == 1) {
                    ep5Var.f.r.m();
                    cn.x1(ep5Var.f.r);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    cn.x1(((jp5) obj).c);
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    cn.x1(((yp5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 24:
                g56 g56Var = (g56) obj;
                if (i == 1 && g56.g0(g56Var).Q) {
                    cn.x1(g56.h0(g56Var).getSearchField());
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    cn.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 27:
                lf7 lf7Var = (lf7) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                lf7Var.i3 = z;
                if (i == 1) {
                    z2 = true;
                }
                lf7Var.j3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w34 w34Var;
        int i3;
        w34 w34Var2;
        bo4 bo4Var;
        h04 h04Var;
        int i4;
        qx3 qx3Var;
        int M0;
        String str;
        TLRPC.User user;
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
                ct2 ct2Var = (ct2) obj;
                ct2Var.w.b(ct2Var.d);
                return;
            case 1:
                qt2 qt2Var = (qt2) obj;
                if (qt2Var.z1.M1) {
                    cn.x1(qt2Var.x1.r);
                    return;
                }
                return;
            case 2:
                qt2 qt2Var2 = ((ot2) obj).f;
                int i8 = qt2.O1;
                qt2Var2.b.invalidate();
                return;
            case 3:
                kt2 kt2Var = (kt2) obj;
                kt2Var.n.F1.b(kt2Var.d);
                return;
            case 4:
            case 21:
            case 22:
            case 24:
            case 25:
            default:
                return;
            case 5:
                ((p33) obj).V0();
                return;
            case 6:
                rl3 rl3Var = (rl3) obj;
                e11 e11Var = rl3Var.s1;
                if (e11Var != null) {
                    hz7 hz7Var = e11Var.c0;
                    if (hz7Var != null && hz7Var.getTop() == e11Var.e0) {
                        z = true;
                    }
                    rl3Var.u1 = !z;
                    e11Var.invalidate();
                    return;
                }
                return;
            case 7:
                vo3 vo3Var = (vo3) obj;
                vo3Var.invalidate();
                vo3Var.c();
                ws5 ws5Var = vo3Var.N;
                if (ws5Var != null) {
                    ws5Var.f(true);
                    return;
                }
                return;
            case 8:
                m34 m34Var = (m34) obj;
                k34 k34Var = m34Var.c;
                d44 d44Var = m34Var.r;
                int i9 = d44.B1;
                d44Var.b.invalidate();
                if (d44Var.d && m34Var.b.M1 && (w34Var = m34Var.d) != null && w34Var.e != null) {
                    d44Var.C0();
                }
                if (m34Var.e.L0() + 7 >= k34Var.b() - 1) {
                    k34Var.F();
                    return;
                }
                return;
            case 9:
                s34 s34Var = (s34) obj;
                r34 r34Var = s34Var.c;
                h34 h34Var = s34Var.b;
                d44 d44Var2 = s34Var.s;
                int i10 = d44.B1;
                d44Var2.b.invalidate();
                if (s34Var.n < 0.0f) {
                    i3 = s34Var.d.H0();
                } else {
                    while (true) {
                        if (i7 < h34Var.getChildCount()) {
                            View childAt = h34Var.getChildAt(i7);
                            if (childAt.getY() + childAt.getHeight() > s34Var.n + h34Var.getPaddingTop()) {
                                h34Var.getClass();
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
                int size = r34Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = r34Var.H.keyAt(size);
                        int valueAt = r34Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    s34Var.e.j(i5, true);
                }
                if (d44Var2.d && h34Var.M1 && (w34Var2 = s34Var.f) != null && w34Var2.e != null) {
                    d44Var2.C0();
                    return;
                }
                return;
            case 10:
                o54 o54Var = (o54) obj;
                g54 g54Var = o54Var.o1;
                if (g54Var != null && o54Var.p1.M1 && g54Var.s) {
                    g54Var.s = false;
                    g54Var.invalidate();
                    return;
                }
                return;
            case 11:
                q54 q54Var = (q54) obj;
                if (i2 != 0) {
                    q54Var.e0 = System.currentTimeMillis() - q54.j0;
                    q54Var.invalidate();
                    return;
                }
                return;
            case 12:
                go4 go4Var = (go4) obj;
                if (go4Var.a.M1 && (bo4Var = go4Var.O) != null && (h04Var = bo4Var.b) != null) {
                    if (h04Var.e) {
                        h04Var.m(true);
                        return;
                    } else {
                        h04Var.l();
                        return;
                    }
                }
                return;
            case 13:
                bp4 bp4Var = (bp4) obj;
                bp4Var.J.invalidate();
                bp4Var.invalidate();
                return;
            case 14:
                ((zp4) obj).B0();
                return;
            case 15:
                ((j65) obj).H0();
                return;
            case 16:
                g85 g85Var = (g85) obj;
                g85Var.g1();
                if (g85Var.m1.M1 && !g85Var.l2) {
                    cn.x1(g85Var.b);
                    return;
                }
                return;
            case 17:
                ((ka5) obj).h(i, i2);
                return;
            case 18:
                ((hd5) obj).s.invalidate();
                return;
            case 19:
                qo5 qo5Var = (qo5) obj;
                tk1 tk1Var = qo5Var.D0;
                if (tk1Var == null) {
                    tk1Var = (tk1) qo5Var.K0(qo5Var.d0);
                    qo5Var.D0 = tk1Var;
                }
                int measuredHeight = tk1Var.getMeasuredHeight() - qo5.u1(qo5Var).getMeasuredHeight();
                float top = qo5Var.D0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                qo5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(qo5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                qo5Var.D0.b.setAlpha(cn.V1(1.0f, 0.0f, min));
                qo5Var.D0.f.setAlpha(cn.V1(1.0f, 0.0f, min));
                qo5Var.D0.c.setAlpha(cn.V1(0.0f, 1.0f, min2));
                int i11 = (qo5Var.E0 > 1.0f ? 1 : (qo5Var.E0 == 1.0f ? 0 : -1));
                tk1 tk1Var2 = qo5Var.D0;
                if (i11 >= 0) {
                    tk1Var2.setTranslationY(top - f);
                    return;
                } else {
                    tk1Var2.setTranslationY(0.0f);
                    return;
                }
            case 20:
                ep5 ep5Var = (ep5) obj;
                int K0 = ep5Var.r.K0();
                View childAt2 = ep5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((fp0) ep5Var.e.c).a((K0 != 0 || i4 < ep5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (qx3Var = ep5Var.t0) != null) {
                    qx3Var.f(i, i2);
                    ep5Var.n0();
                    return;
                }
                return;
            case 23:
                zs5 zs5Var = (zs5) obj;
                if (zs5Var.a.M1) {
                    cn.x1(zs5Var.fragmentView);
                    return;
                }
                return;
            case 26:
                di6 di6Var = (di6) recyclerView.getLayoutManager();
                qe7 qe7Var = (qe7) obj;
                he7 he7Var = qe7Var.C;
                if (qe7Var.x && !qe7Var.w && di6Var != null) {
                    if (qe7Var.f.b() - di6Var.M0() < 10) {
                        cn.r(he7Var);
                        cn.g3(he7Var);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                lf7 lf7Var = (lf7) obj;
                gp9 layoutManager = lf7Var.getLayoutManager();
                mf7 mf7Var = lf7Var.m3;
                ff7 ff7Var = mf7Var.d;
                if (layoutManager == ff7Var) {
                    M0 = ff7Var.M0();
                } else {
                    M0 = mf7Var.c.M0();
                }
                if (M0 != -1) {
                    i6 = M0;
                }
                if (i6 > 0) {
                    cf7 cf7Var = mf7Var.f;
                    if (M0 > cf7Var.Q0 - 5 && cf7Var.y0 == 0 && (str = cf7Var.w0) != null && str.length() != 0 && (user = cf7Var.A0) != null && (str2 = cf7Var.v0) != null) {
                        cf7Var.T(true, user, str2, cf7Var.w0);
                    }
                }
                lf7Var.canScrollVertically(1);
                mf7Var.n(!lf7Var.canScrollVertically(-1));
                mf7Var.b();
                return;
            case 28:
                aj7 aj7Var = (aj7) obj;
                ac1 ac1Var = aj7Var.b;
                ew ewVar = aj7Var.f;
                for (int i12 = 0; i12 < ewVar.getChildCount(); i12++) {
                    View childAt3 = ewVar.getChildAt(i12);
                    if (childAt3 instanceof eg2) {
                        ((eg2) childAt3).O3(ac1Var.getMeasuredWidth(), ac1Var.getBackgroundSizeY());
                    }
                }
                ui7 ui7Var = aj7Var.e;
                if (ui7Var != null) {
                    ui7Var.v();
                    return;
                }
                return;
            case 29:
                ((fk7) obj).N.invalidate();
                return;
        }
    }
}
