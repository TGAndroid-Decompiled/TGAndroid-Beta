package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
public final class rc7 extends ag9 {
    public final byte a;
    public final Object b;

    public rc7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ue9 ue9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        pu8 pu8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                return;
            case 2:
                if (i == 1) {
                    nm.x1(((cp7) obj).S1.getEditText());
                    return;
                }
                return;
            case 3:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 19:
            case 22:
            case 23:
            case 24:
            case 27:
            default:
                return;
            case 4:
                if (i == 1) {
                    nm.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    nm.x1(((sh8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 6:
                return;
            case 7:
                ir8 ir8Var = (ir8) obj;
                br8 br8Var = ir8Var.k1;
                if (i == 0) {
                    int M = nm.M(13.0f);
                    int i3 = ir8Var.x1;
                    int i4 = ir8Var.u0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && br8Var.canScrollVertically(1) && (ue9Var = (ue9) br8Var.N(0)) != null) {
                        View view2 = ue9Var.a;
                        if (view2.getTop() > nm.M(7.0f)) {
                            br8Var.C0(0, view2.getTop() - nm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = nm.M(16.0f) + aVar.getBottom();
                    int i5 = (premiumPreviewFragment.j0 > 0.5f ? 1 : (premiumPreviewFragment.j0 == 0.5f ? 0 : -1));
                    kf9 kf9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        kf9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        return;
                    }
                    if (kf9Var.getLayoutManager() != null) {
                        view = premiumPreviewFragment.a.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null && view.getTop() < 0) {
                        premiumPreviewFragment.a.C0(0, view.getTop(), null);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ft8 ft8Var = (ft8) obj;
                if (i == 1) {
                    ft8Var.o3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        pu8 pu8Var2 = (pu8) ft8Var.getChildAt(i6);
                        if (pu8Var == null || pu8Var2.a > pu8Var.a) {
                            pu8Var = pu8Var2;
                        }
                    }
                    if (pu8Var != null) {
                        ft8Var.I1(pu8Var, true);
                        ft8Var.o3 = false;
                        ft8Var.C0(0, pu8Var.getTop() - ((ft8Var.getMeasuredHeight() - pu8Var.getMeasuredHeight()) / 2), nm.H);
                    }
                    ft8Var.J1();
                    return;
                }
                nm.r(ft8Var.p3);
                return;
            case 12:
                if (i == 0) {
                    ((g89) obj).w = false;
                    return;
                }
                return;
            case 14:
                kf9 kf9Var2 = (kf9) obj;
                boolean z2 = kf9Var2.x2;
                if (i == 0) {
                    if (z2) {
                        kf9Var2.x2 = false;
                        yv7.e().k(102, 512);
                    }
                } else if (!z2 && kf9Var2.z1) {
                    kf9Var2.x2 = true;
                    yv7.e().k(101, 512);
                }
                if (i != 0 && kf9Var2.P1 != null) {
                    ey4 ey4Var = kf9Var2.g1;
                    if (ey4Var != null) {
                        nm.r(ey4Var);
                        kf9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        kf9Var2.O1.x0(obtain);
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    kf9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = kf9Var2.P1;
                    kf9Var2.s1(view3, 0.0f, 0.0f, false);
                    kf9Var2.P1 = null;
                    kf9Var2.v1(view3, null);
                    kf9Var2.R1 = false;
                }
                ag9 ag9Var = kf9Var2.c1;
                if (ag9Var != null) {
                    ag9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                kf9Var2.M1 = z;
                if (z) {
                    kf9Var2.N1 = true;
                    return;
                }
                return;
            case 16:
                if (i == 0) {
                    ol9 ol9Var = (ol9) obj;
                    if (ol9Var.h != null) {
                        int h = (di0.h(ol9Var.J) - ol9Var.J) - ((a.getCurrentActionBarHeight() - nm.M(46.0f)) / 2);
                        float f = ol9Var.H;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    ol9Var.h.D0(i2, 200, h63.h);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                if (i == 1) {
                    nm.x1(((gm9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 20:
                e4a e4aVar = (e4a) obj;
                if (i == 1) {
                    nm.x1(e4aVar.J.getCurrentFocus());
                }
                e4aVar.a();
                return;
            case 21:
                if (i == 0) {
                    z9a z9aVar = (z9a) obj;
                    if (z9aVar.c2) {
                        z9aVar.c2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    nm.x1(((waa) obj).S1.getEditText());
                    return;
                }
                return;
            case 26:
                cca ccaVar = (cca) obj;
                if (i == 0) {
                    ccaVar.c0 = true;
                    ccaVar.invalidate();
                }
                if (i == 1) {
                    ccaVar.c0 = false;
                    wq wqVar = ccaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) wqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) wqVar.c).cancel();
                        wqVar.c = null;
                    }
                    nm.x1(ccaVar);
                    return;
                }
                return;
            case 28:
                if (i == 0) {
                    zja zjaVar = (zja) obj;
                    if (zjaVar.I != null) {
                        tta ttaVar = zjaVar.d;
                        if (ttaVar == null || !ttaVar.x()) {
                            float f3 = zjaVar.b0;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                t4f t4fVar = zjaVar.c;
                                if (i7 >= 0) {
                                    t4fVar.C0(0, (int) (-(zjaVar.d0 - zjaVar.c0)), h63.h);
                                    return;
                                } else {
                                    t4fVar.C0(0, (int) Math.ceil(zjaVar.c0 - zjaVar.e0), h63.h);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        zm5 zm5Var;
        iu3 iu3Var;
        re9 re9Var;
        byte b = this.a;
        kg9 kg9Var = null;
        float f = 0.0f;
        boolean z = true;
        int i3 = 0;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vc7) obj).N.invalidate();
                return;
            case 1:
                dd7 dd7Var = (dd7) obj;
                int K0 = dd7Var.h.K0();
                if (K0 != -1) {
                    i3 = Math.abs(dd7Var.h.M0() - K0) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i3 > 0 && !dd7Var.Z && !dd7Var.I && !dd7Var.y.isEmpty() && K0 + i3 >= b2 - 5 && dd7Var.H) {
                    dd7Var.p0();
                    return;
                }
                return;
            case 2:
            case 18:
            case 20:
            case 25:
            default:
                return;
            case 3:
                yt7 yt7Var = (yt7) obj;
                if (!yt7Var.r && !yt7Var.s && yt7Var.w && yt7Var.a.i3.M0() >= yt7Var.a.j3.H.size() - 6) {
                    yt7Var.n0(false);
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                sh8 sh8Var = (sh8) obj;
                if (sh8Var.N == null) {
                    int K02 = sh8Var.Q.K0();
                    if (K02 == -1) {
                        abs = 0;
                    } else {
                        abs = Math.abs(sh8Var.Q.M0() - K02) + 1;
                    }
                    if (abs > 0 && K02 + abs > sh8Var.Q.A() - 2 && !sh8Var.r && !sh8Var.s) {
                        if (sh8Var.a) {
                            z2 = true;
                        }
                        sh8Var.q0(sh8Var.w, sh8Var.x, z2, true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                iq8 iq8Var = (iq8) obj;
                if (i2 != 0 && (zm5Var = iq8Var.h) != null) {
                    zm5Var.a();
                }
                enb enbVar = iq8Var.U;
                if (enbVar != null && enbVar.s) {
                    cnb delegate = enbVar.getDelegate();
                    if (delegate instanceof lq8) {
                        qje qjeVar = iq8Var.c;
                        View I = qjeVar.I((lq8) delegate);
                        if (I != null) {
                            kg9Var = qjeVar.W(I);
                        }
                        if (kg9Var != null) {
                            View view = kg9Var.a;
                            int direction = iq8Var.U.getDirection();
                            enb enbVar2 = iq8Var.U;
                            if (direction == 0) {
                                enbVar2.setTranslationY((view.getY() - nm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                enbVar2.setTranslationY(view.getY());
                            }
                            tb6 tb6Var = iq8Var.d;
                            if (!tb6Var.c.h(view) || !tb6Var.d.h(view)) {
                                iq8Var.U.f();
                                return;
                            }
                            return;
                        }
                        iq8Var.U.f();
                        return;
                    }
                    iq8Var.U.f();
                    return;
                }
                return;
            case 7:
                ir8 ir8Var = (ir8) obj;
                if (ir8Var.k1.getChildCount() > 0) {
                    ir8Var.C0();
                    return;
                }
                return;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (iu3Var = premiumPreviewFragment.A0) != null) {
                    iu3Var.f(i, i2);
                    premiumPreviewFragment.v0();
                    return;
                }
                return;
            case 9:
                ft8 ft8Var = (ft8) obj;
                if (recyclerView.getScrollState() == 1) {
                    ft8Var.I1(null, true);
                }
                ft8Var.invalidate();
                return;
            case 10:
                ((PrivacyControlActivity) obj).X0();
                return;
            case 11:
                gw8 gw8Var = (gw8) obj;
                if (!gw8Var.getMessagesController().E0) {
                    int abs2 = Math.abs(gw8Var.b.M0() - gw8Var.b.K0()) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && gw8Var.b.M0() >= b3 - 10) {
                        gw8Var.getMessagesController().H0(false);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                g89 g89Var = (g89) obj;
                if (!g89Var.w) {
                    g89Var.h.a(g89Var.f(g89Var.c()), true);
                    return;
                }
                return;
            case 13:
                vc9 vc9Var = (vc9) obj;
                sc8 sc8Var = vc9Var.b;
                int[] iArr = vc9Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i4, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof tc9) {
                        ((tc9) childAt).h = min;
                    } else {
                        childAt.setScaleX(min);
                        childAt.setScaleY(min);
                    }
                    View childAt2 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                    childAt2.getLocationInWindow(iArr);
                    float min2 = ((1.0f - Math.min(1.0f, (-Math.min((recyclerView.getWidth() + i4) - (childAt2.getWidth() + iArr[0]), 0.0f)) / childAt2.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min2)) {
                        min2 = 1.0f;
                    }
                    if (childAt2 instanceof tc9) {
                        ((tc9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i5 = 1; i5 < sc8Var.getChildCount() - 1; i5++) {
                    View childAt3 = sc8Var.getChildAt(i5);
                    if (childAt3 instanceof tc9) {
                        ((tc9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                vc9Var.invalidate();
                return;
            case 14:
                kf9 kf9Var = (kf9) obj;
                Rect rect = kf9Var.I1;
                ag9 ag9Var = kf9Var.c1;
                if (ag9Var != null) {
                    ag9Var.b(recyclerView, i, i2);
                }
                if (kf9Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    wu9 wu9Var = kf9Var.F1;
                    if (wu9Var != null) {
                        wu9Var.setBounds(rect);
                    }
                    kf9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                kf9Var.S0(false);
                if (i2 != 0 && (re9Var = kf9Var.h1) != null) {
                    re9Var.c();
                }
                ve9 ve9Var = kf9Var.W1;
                if (ve9Var != null) {
                    kf9Var.l1(ve9Var, 700, false);
                    return;
                }
                return;
            case 15:
                tj9 tj9Var = (tj9) obj;
                tj9Var.e.invalidate();
                uj9 uj9Var = tj9Var.w;
                int i6 = uj9.u1;
                uj9Var.b.invalidate();
                return;
            case 16:
                ol9 ol9Var = (ol9) obj;
                if (ol9Var.p0()) {
                    ol9Var.d.q(false);
                }
                ol9Var.F0();
                return;
            case 17:
                ((nl9) obj).U0();
                return;
            case 19:
                ((d89) obj).run();
                return;
            case 21:
                z9a z9aVar = (z9a) obj;
                z9aVar.a1();
                if (z9aVar.m1.M1 && !z9aVar.c2) {
                    nm.x1(z9aVar.b);
                    return;
                }
                return;
            case 22:
                daa daaVar = (daa) obj;
                if (daaVar.m1.M1) {
                    nm.x1(daaVar.W1);
                }
                daaVar.W0();
                return;
            case 23:
                iaa iaaVar = (iaa) obj;
                if (iaaVar.V0()) {
                    iaaVar.S1.a();
                    return;
                }
                return;
            case 24:
                ((laa) obj).U0();
                return;
            case 26:
                cca ccaVar = (cca) obj;
                ccaVar.a();
                ccaVar.invalidate();
                return;
            case 27:
                ky1 ky1Var = (ky1) obj;
                View view2 = ky1Var.v;
                if (ky1Var.x.H0() == 0) {
                    z = false;
                }
                Boolean bool = ky1Var.y;
                if (bool == null || z != bool.booleanValue()) {
                    view2.animate().cancel();
                    ViewPropertyAnimator animate = view2.animate();
                    if (z) {
                        f = 1.0f;
                    }
                    animate.alpha(f).setDuration(150L).start();
                    ky1Var.y = Boolean.valueOf(z);
                    return;
                }
                return;
            case 28:
                zja zjaVar = (zja) obj;
                zjaVar.w0(false, true);
                zjaVar.x0();
                if (zjaVar.c.M1) {
                    nm.x1(zjaVar.fragmentView);
                    return;
                }
                return;
            case 29:
                ((rra) obj).A0();
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i) {
    }

    private final void e(RecyclerView recyclerView, int i, int i2) {
    }
}
