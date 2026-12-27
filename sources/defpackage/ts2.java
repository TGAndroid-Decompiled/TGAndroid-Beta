package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class ts2 extends fp9 {
    public final byte a;
    public final Object b;

    public ts2(Object obj, byte b) {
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
                gt2 gt2Var = (gt2) obj;
                if (i == 0) {
                    gt2Var.e = !gt2Var.d.canScrollVertically(-1);
                    gt2Var.d.canScrollVertically(1);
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
                    an.x1(((a33) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                n34 n34Var = (n34) obj;
                if (i == 0 && n34Var.n >= 0.0f && !n34Var.b.canScrollVertically(-1)) {
                    n34Var.n = -1.0f;
                    return;
                }
                return;
            case 11:
                k54 k54Var = (k54) obj;
                if (i == 1) {
                    z2 = true;
                }
                k54Var.g0 = z2;
                if (i != 0) {
                    k54Var.e0 = System.currentTimeMillis() - k54.j0;
                }
                k54Var.invalidate();
                return;
            case 16:
                if (i == 0) {
                    b85 b85Var = (b85) obj;
                    if (b85Var.l2) {
                        b85Var.l2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((ea5) obj).g++;
                return;
            case 18:
                bd5 bd5Var = (bd5) obj;
                if (i == 0) {
                    int M = an.M(16.0f) + bd5Var.x0().getBottom();
                    int i2 = (bd5Var.w > 0.5f ? 1 : (bd5Var.w == 0.5f ? 0 : -1));
                    oo9 oo9Var = bd5Var.c;
                    if (i2 > 0) {
                        oo9Var.C0(0, bd5Var.r - M, null);
                        return;
                    }
                    if (oo9Var.getLayoutManager() != null) {
                        view = bd5Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (bd5Var.y0() + view.getTop() < 0.0f) {
                            bd5Var.c.C0(0, Math.round(bd5Var.y0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ho5 ho5Var = (ho5) obj;
                if (i == 0) {
                    float f = ho5Var.E0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = ho5.v1(ho5Var).getBottom();
                        ap9 layoutManager = ho5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            ho5Var.Q.C0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (ho5Var.Q.getLayoutManager() != null) {
                            view2 = ho5Var.Q.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            ho5Var.Q.C0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 20:
                vo5 vo5Var = (vo5) obj;
                if (i == 1) {
                    vo5Var.f.r.m();
                    an.x1(vo5Var.f.r);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    an.x1(((ap5) obj).c);
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    an.x1(((pp5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 24:
                y46 y46Var = (y46) obj;
                if (i == 1 && y46.h0(y46Var).Q) {
                    an.x1(y46.i0(y46Var).getSearchField());
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    an.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 27:
                cf7 cf7Var = (cf7) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                cf7Var.i3 = z;
                if (i == 1) {
                    z2 = true;
                }
                cf7Var.j3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        r34 r34Var;
        int i3;
        r34 r34Var2;
        un4 un4Var;
        b04 b04Var;
        int i4;
        kx3 kx3Var;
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
                us2 us2Var = (us2) obj;
                us2Var.w.b(us2Var.d);
                return;
            case 1:
                it2 it2Var = (it2) obj;
                if (it2Var.z1.M1) {
                    an.x1(it2Var.x1.r);
                    return;
                }
                return;
            case 2:
                it2 it2Var2 = ((gt2) obj).f;
                int i8 = it2.O1;
                it2Var2.b.invalidate();
                return;
            case 3:
                ct2 ct2Var = (ct2) obj;
                ct2Var.n.F1.b(ct2Var.d);
                return;
            case 4:
            case 21:
            case 22:
            case 24:
            case 25:
            default:
                return;
            case 5:
                ((h33) obj).V0();
                return;
            case 6:
                kl3 kl3Var = (kl3) obj;
                y01 y01Var = kl3Var.s1;
                if (y01Var != null) {
                    ez7 ez7Var = y01Var.c0;
                    if (ez7Var != null && ez7Var.getTop() == y01Var.e0) {
                        z = true;
                    }
                    kl3Var.u1 = !z;
                    y01Var.invalidate();
                    return;
                }
                return;
            case 7:
                oo3 oo3Var = (oo3) obj;
                oo3Var.invalidate();
                oo3Var.c();
                ns5 ns5Var = oo3Var.N;
                if (ns5Var != null) {
                    ns5Var.f(true);
                    return;
                }
                return;
            case 8:
                h34 h34Var = (h34) obj;
                f34 f34Var = h34Var.c;
                y34 y34Var = h34Var.r;
                int i9 = y34.B1;
                y34Var.b.invalidate();
                if (y34Var.d && h34Var.b.M1 && (r34Var = h34Var.d) != null && r34Var.e != null) {
                    y34Var.C0();
                }
                if (h34Var.e.L0() + 7 >= f34Var.b() - 1) {
                    f34Var.F();
                    return;
                }
                return;
            case 9:
                n34 n34Var = (n34) obj;
                m34 m34Var = n34Var.c;
                c34 c34Var = n34Var.b;
                y34 y34Var2 = n34Var.s;
                int i10 = y34.B1;
                y34Var2.b.invalidate();
                if (n34Var.n < 0.0f) {
                    i3 = n34Var.d.H0();
                } else {
                    while (true) {
                        if (i7 < c34Var.getChildCount()) {
                            View childAt = c34Var.getChildAt(i7);
                            if (childAt.getY() + childAt.getHeight() > n34Var.n + c34Var.getPaddingTop()) {
                                c34Var.getClass();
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
                int size = m34Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = m34Var.H.keyAt(size);
                        int valueAt = m34Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    n34Var.e.j(i5, true);
                }
                if (y34Var2.d && c34Var.M1 && (r34Var2 = n34Var.f) != null && r34Var2.e != null) {
                    y34Var2.C0();
                    return;
                }
                return;
            case 10:
                i54 i54Var = (i54) obj;
                a54 a54Var = i54Var.o1;
                if (a54Var != null && i54Var.p1.M1 && a54Var.s) {
                    a54Var.s = false;
                    a54Var.invalidate();
                    return;
                }
                return;
            case 11:
                k54 k54Var = (k54) obj;
                if (i2 != 0) {
                    k54Var.e0 = System.currentTimeMillis() - k54.j0;
                    k54Var.invalidate();
                    return;
                }
                return;
            case 12:
                zn4 zn4Var = (zn4) obj;
                if (zn4Var.a.M1 && (un4Var = zn4Var.O) != null && (b04Var = un4Var.b) != null) {
                    if (b04Var.e) {
                        b04Var.m(true);
                        return;
                    } else {
                        b04Var.l();
                        return;
                    }
                }
                return;
            case 13:
                so4 so4Var = (so4) obj;
                so4Var.J.invalidate();
                so4Var.invalidate();
                return;
            case 14:
                ((qp4) obj).B0();
                return;
            case 15:
                ((d65) obj).G0();
                return;
            case 16:
                b85 b85Var = (b85) obj;
                b85Var.g1();
                if (b85Var.m1.M1 && !b85Var.l2) {
                    an.x1(b85Var.b);
                    return;
                }
                return;
            case 17:
                ((ea5) obj).h(i, i2);
                return;
            case 18:
                ((bd5) obj).s.invalidate();
                return;
            case 19:
                ho5 ho5Var = (ho5) obj;
                nk1 nk1Var = ho5Var.D0;
                if (nk1Var == null) {
                    nk1Var = (nk1) ho5Var.K0(ho5Var.d0);
                    ho5Var.D0 = nk1Var;
                }
                int measuredHeight = nk1Var.getMeasuredHeight() - ho5.u1(ho5Var).getMeasuredHeight();
                float top = ho5Var.D0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                ho5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(ho5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                ho5Var.D0.b.setAlpha(an.V1(1.0f, 0.0f, min));
                ho5Var.D0.f.setAlpha(an.V1(1.0f, 0.0f, min));
                ho5Var.D0.c.setAlpha(an.V1(0.0f, 1.0f, min2));
                int i11 = (ho5Var.E0 > 1.0f ? 1 : (ho5Var.E0 == 1.0f ? 0 : -1));
                nk1 nk1Var2 = ho5Var.D0;
                if (i11 >= 0) {
                    nk1Var2.setTranslationY(top - f);
                    return;
                } else {
                    nk1Var2.setTranslationY(0.0f);
                    return;
                }
            case 20:
                vo5 vo5Var = (vo5) obj;
                int K0 = vo5Var.r.K0();
                View childAt2 = vo5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((bp0) vo5Var.e.c).a((K0 != 0 || i4 < vo5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (kx3Var = vo5Var.t0) != null) {
                    kx3Var.f(i, i2);
                    vo5Var.o0();
                    return;
                }
                return;
            case 23:
                qs5 qs5Var = (qs5) obj;
                if (qs5Var.a.M1) {
                    an.x1(qs5Var.fragmentView);
                    return;
                }
                return;
            case 26:
                xh6 xh6Var = (xh6) recyclerView.getLayoutManager();
                ie7 ie7Var = (ie7) obj;
                zd7 zd7Var = ie7Var.C;
                if (ie7Var.x && !ie7Var.w && xh6Var != null) {
                    if (ie7Var.f.b() - xh6Var.M0() < 10) {
                        an.r(zd7Var);
                        an.h3(zd7Var);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                cf7 cf7Var = (cf7) obj;
                ap9 layoutManager = cf7Var.getLayoutManager();
                df7 df7Var = cf7Var.m3;
                xe7 xe7Var = df7Var.d;
                if (layoutManager == xe7Var) {
                    M0 = xe7Var.M0();
                } else {
                    M0 = df7Var.c.M0();
                }
                if (M0 != -1) {
                    i6 = M0;
                }
                if (i6 > 0) {
                    ue7 ue7Var = df7Var.f;
                    if (M0 > ue7Var.Q0 - 5 && ue7Var.y0 == 0 && (str = ue7Var.w0) != null && str.length() != 0 && (user = ue7Var.A0) != null && (str2 = ue7Var.v0) != null) {
                        ue7Var.T(true, user, str2, ue7Var.w0);
                    }
                }
                cf7Var.canScrollVertically(1);
                df7Var.n(!cf7Var.canScrollVertically(-1));
                df7Var.b();
                return;
            case 28:
                ri7 ri7Var = (ri7) obj;
                ub1 ub1Var = ri7Var.b;
                cw cwVar = ri7Var.f;
                for (int i12 = 0; i12 < cwVar.getChildCount(); i12++) {
                    View childAt3 = cwVar.getChildAt(i12);
                    if (childAt3 instanceof wf2) {
                        ((wf2) childAt3).P3(ub1Var.getMeasuredWidth(), ub1Var.getBackgroundSizeY());
                    }
                }
                li7 li7Var = ri7Var.e;
                if (li7Var != null) {
                    li7Var.v();
                    return;
                }
                return;
            case 29:
                ((vj7) obj).N.invalidate();
                return;
        }
    }
}
