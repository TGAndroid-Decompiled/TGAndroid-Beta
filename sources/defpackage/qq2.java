package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class qq2 extends yf9 {
    public final byte a;
    public final Object b;

    public qq2(Object obj, byte b) {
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
                vq2 vq2Var = (vq2) obj;
                if (i == 0) {
                    vq2Var.e = !vq2Var.d.canScrollVertically(-1);
                    vq2Var.d.canScrollVertically(1);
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
                    bm.w1(((r03) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                bz3 bz3Var = (bz3) obj;
                if (i == 0 && bz3Var.n >= 0.0f && !bz3Var.b.canScrollVertically(-1)) {
                    bz3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                a14 a14Var = (a14) obj;
                if (i == 1) {
                    z2 = true;
                }
                a14Var.d0 = z2;
                if (i != 0) {
                    a14Var.b0 = System.currentTimeMillis() - a14.g0;
                }
                a14Var.invalidate();
                return;
            case 15:
                if (i == 0) {
                    d25 d25Var = (d25) obj;
                    if (d25Var.i2) {
                        d25Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((y35) obj).g++;
                return;
            case 17:
                p65 p65Var = (p65) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + p65Var.p0().getBottom();
                    int i2 = (p65Var.w > 0.5f ? 1 : (p65Var.w == 0.5f ? 0 : -1));
                    hf9 hf9Var = p65Var.c;
                    if (i2 > 0) {
                        hf9Var.A0(0, p65Var.r - M, null);
                        return;
                    }
                    if (hf9Var.getLayoutManager() != null) {
                        view = p65Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (p65Var.q0() + view.getTop() < 0.0f) {
                            p65Var.c.A0(0, Math.round(p65Var.q0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                qh5 qh5Var = (qh5) obj;
                if (i == 0) {
                    float f = qh5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = qh5.n1(qh5Var).getBottom();
                        tf9 layoutManager = qh5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            qh5Var.N.A0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (qh5Var.N.getLayoutManager() != null) {
                            view2 = qh5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            qh5Var.N.A0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 19:
                ei5 ei5Var = (ei5) obj;
                if (i == 1) {
                    ei5Var.f.r.m();
                    bm.w1(ei5Var.f.r);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    bm.w1(((ki5) obj).c);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    bm.w1(((aj5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 23:
                wx5 wx5Var = (wx5) obj;
                if (i == 1 && wx5.Z(wx5Var).N) {
                    bm.w1(wx5.a0(wx5Var).getSearchField());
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
                t77 t77Var = (t77) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                t77Var.g3 = z;
                if (i == 1) {
                    z2 = true;
                }
                t77Var.h3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fz3 fz3Var;
        int i3;
        fz3 fz3Var2;
        ui4 ui4Var;
        xv3 xv3Var;
        int i4;
        et3 et3Var;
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
                xq2 xq2Var = (xq2) obj;
                if (xq2Var.w1.J1) {
                    bm.w1(xq2Var.u1.r);
                    return;
                }
                return;
            case 1:
                xq2 xq2Var2 = ((vq2) obj).f;
                int i9 = xq2.L1;
                xq2Var2.b.invalidate();
                return;
            case 2:
                rq2 rq2Var = (rq2) obj;
                rq2Var.n.C1.b(rq2Var.d);
                return;
            case 3:
            case 20:
            case 21:
            case 23:
            case 24:
            default:
                return;
            case 4:
                ((y03) obj).U0();
                return;
            case 5:
                nh3 nh3Var = (nh3) obj;
                qz0 qz0Var = nh3Var.p1;
                if (qz0Var != null) {
                    er7 er7Var = qz0Var.V;
                    if (er7Var != null && er7Var.getTop() == qz0Var.a0) {
                        z = true;
                    }
                    nh3Var.r1 = !z;
                    qz0Var.invalidate();
                    return;
                }
                return;
            case 6:
                qk3 qk3Var = (qk3) obj;
                qk3Var.invalidate();
                qk3Var.c();
                yl5 yl5Var = qk3Var.K;
                if (yl5Var != null) {
                    yl5Var.f(true);
                    return;
                }
                return;
            case 7:
                vy3 vy3Var = (vy3) obj;
                ty3 ty3Var = vy3Var.c;
                mz3 mz3Var = vy3Var.r;
                int i10 = mz3.y1;
                mz3Var.b.invalidate();
                if (mz3Var.d && vy3Var.b.J1 && (fz3Var = vy3Var.d) != null && fz3Var.e != null) {
                    mz3Var.B0();
                }
                if (vy3Var.e.L0() + 7 >= ty3Var.b() - 1) {
                    ty3Var.F();
                    return;
                }
                return;
            case 8:
                bz3 bz3Var = (bz3) obj;
                az3 az3Var = bz3Var.c;
                ry3 ry3Var = bz3Var.b;
                mz3 mz3Var2 = bz3Var.s;
                int i11 = mz3.y1;
                mz3Var2.b.invalidate();
                if (bz3Var.n < 0.0f) {
                    i3 = bz3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < ry3Var.getChildCount()) {
                            View childAt = ry3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > bz3Var.n + ry3Var.getPaddingTop()) {
                                ry3Var.getClass();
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
                int size = az3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = az3Var.E.keyAt(size);
                        int valueAt = az3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    bz3Var.e.j(i5, true);
                }
                if (mz3Var2.d && ry3Var.J1 && (fz3Var2 = bz3Var.f) != null && fz3Var2.e != null) {
                    mz3Var2.B0();
                    return;
                }
                return;
            case 9:
                y04 y04Var = (y04) obj;
                q04 q04Var = y04Var.l1;
                if (q04Var != null && y04Var.m1.J1 && q04Var.x) {
                    q04Var.x = false;
                    q04Var.invalidate();
                    return;
                }
                return;
            case 10:
                a14 a14Var = (a14) obj;
                if (i2 != 0) {
                    a14Var.b0 = System.currentTimeMillis() - a14.g0;
                    a14Var.invalidate();
                    return;
                }
                return;
            case 11:
                zi4 zi4Var = (zi4) obj;
                if (zi4Var.a.J1 && (ui4Var = zi4Var.L) != null && (xv3Var = ui4Var.b) != null) {
                    if (xv3Var.e) {
                        xv3Var.m(true);
                        return;
                    } else {
                        xv3Var.l();
                        return;
                    }
                }
                return;
            case 12:
                rj4 rj4Var = (rj4) obj;
                rj4Var.G.invalidate();
                rj4Var.invalidate();
                return;
            case 13:
                ((mk4) obj).A0();
                return;
            case 14:
                ((g05) obj).E0();
                return;
            case 15:
                d25 d25Var = (d25) obj;
                d25Var.e1();
                if (d25Var.j1.J1 && !d25Var.i2) {
                    bm.w1(d25Var.b);
                    return;
                }
                return;
            case 16:
                ((y35) obj).h(i, i2);
                return;
            case 17:
                ((p65) obj).s.invalidate();
                return;
            case 18:
                qh5 qh5Var = (qh5) obj;
                aj1 aj1Var = qh5Var.A0;
                if (aj1Var == null) {
                    aj1Var = (aj1) qh5Var.C0(qh5Var.a0);
                    qh5Var.A0 = aj1Var;
                }
                int measuredHeight = aj1Var.getMeasuredHeight() - qh5.m1(qh5Var).getMeasuredHeight();
                float top = qh5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                qh5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(qh5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                qh5Var.A0.b.setAlpha(bm.U1(1.0f, 0.0f, min));
                qh5Var.A0.f.setAlpha(bm.U1(1.0f, 0.0f, min));
                qh5Var.A0.c.setAlpha(bm.U1(0.0f, 1.0f, min2));
                int i12 = (qh5Var.B0 > 1.0f ? 1 : (qh5Var.B0 == 1.0f ? 0 : -1));
                aj1 aj1Var2 = qh5Var.A0;
                if (i12 >= 0) {
                    aj1Var2.setTranslationY(top - f);
                    return;
                } else {
                    aj1Var2.setTranslationY(0.0f);
                    return;
                }
            case 19:
                ei5 ei5Var = (ei5) obj;
                int K0 = ei5Var.r.K0();
                View childAt2 = ei5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((nn0) ei5Var.e.c).a((K0 != 0 || i4 < ei5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (et3Var = ei5Var.q0) != null) {
                    et3Var.f(i, i2);
                    ei5Var.g0();
                    return;
                }
                return;
            case 22:
                bm5 bm5Var = (bm5) obj;
                if (bm5Var.a.J1) {
                    bm.w1(bm5Var.fragmentView);
                    return;
                }
                return;
            case 25:
                ra6 ra6Var = (ra6) recyclerView.getLayoutManager();
                x67 x67Var = (x67) obj;
                o67 o67Var = x67Var.C;
                if (x67Var.x && !x67Var.w && ra6Var != null) {
                    if (x67Var.f.b() - ra6Var.M0() < 10) {
                        bm.r(o67Var);
                        bm.f3(o67Var);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                t77 t77Var = (t77) obj;
                tf9 layoutManager = t77Var.getLayoutManager();
                u77 u77Var = t77Var.k3;
                n77 n77Var = u77Var.d;
                if (layoutManager == n77Var) {
                    M0 = n77Var.M0();
                } else {
                    M0 = u77Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    k77 k77Var = u77Var.f;
                    if (M0 > k77Var.N0 - 5 && k77Var.v0 == 0 && (str = k77Var.t0) != null && str.length() != 0 && (user = k77Var.x0) != null && (str2 = k77Var.s0) != null) {
                        k77Var.T(true, user, str2, k77Var.t0);
                    }
                }
                t77Var.canScrollVertically(1);
                u77Var.n(!t77Var.canScrollVertically(-1));
                u77Var.b();
                return;
            case 27:
                lb7 lb7Var = (lb7) obj;
                ha1 ha1Var = lb7Var.b;
                cv cvVar = lb7Var.f;
                for (int i13 = 0; i13 < cvVar.getChildCount(); i13++) {
                    View childAt3 = cvVar.getChildAt(i13);
                    if (childAt3 instanceof vd2) {
                        ((vd2) childAt3).y3(ha1Var.getMeasuredWidth(), ha1Var.getBackgroundSizeY());
                    }
                }
                fb7 fb7Var = lb7Var.e;
                if (fb7Var != null) {
                    fb7Var.v();
                    return;
                }
                return;
            case 28:
                ((pc7) obj).K.invalidate();
                return;
            case 29:
                zc7 zc7Var = (zc7) obj;
                int K02 = zc7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(zc7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !zc7Var.W && !zc7Var.F && !zc7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && zc7Var.E) {
                    zc7Var.h0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
