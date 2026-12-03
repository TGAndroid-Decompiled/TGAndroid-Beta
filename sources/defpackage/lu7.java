package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class lu7 extends ed9 {
    public final byte a;
    public final Object b;

    public lu7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        vb9 vb9Var;
        a aVar;
        View view;
        byte b = this.a;
        ir8 ir8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    ol.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    ol.u1(((je8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                return;
            case 3:
                ao8 ao8Var = (ao8) obj;
                un8 un8Var = ao8Var.h1;
                if (i == 0) {
                    int M = ol.M(13.0f);
                    int i2 = ao8Var.u1;
                    int i3 = ao8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && un8Var.canScrollVertically(1) && (vb9Var = (vb9) un8Var.L(0)) != null) {
                        View view2 = vb9Var.a;
                        if (view2.getTop() > ol.M(7.0f)) {
                            un8Var.A0(0, view2.getTop() - ol.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = ol.M(16.0f) + aVar.getBottom();
                    int i4 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    lc9 lc9Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        lc9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (lc9Var.getLayoutManager() != null) {
                        view = premiumPreviewFragment.a.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null && view.getTop() < 0) {
                        premiumPreviewFragment.a.A0(0, view.getTop(), null);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                wp8 wp8Var = (wp8) obj;
                if (i == 1) {
                    wp8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        ir8 ir8Var2 = (ir8) wp8Var.getChildAt(i5);
                        if (ir8Var == null || ir8Var2.a > ir8Var.a) {
                            ir8Var = ir8Var2;
                        }
                    }
                    if (ir8Var != null) {
                        wp8Var.G1(ir8Var, true);
                        wp8Var.l3 = false;
                        wp8Var.A0(0, ir8Var.getTop() - ((wp8Var.getMeasuredHeight() - ir8Var.getMeasuredHeight()) / 2), ol.H);
                    }
                    wp8Var.H1();
                    return;
                }
                ol.r(wp8Var.m3);
                return;
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case 13:
            case 15:
            case 18:
            case 19:
            default:
                return;
            case 8:
                if (i == 0) {
                    ((z49) obj).w = false;
                    return;
                }
                return;
            case 10:
                lc9 lc9Var2 = (lc9) obj;
                boolean z2 = lc9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        lc9Var2.u2 = false;
                        ds7.e().k(100, 512);
                    }
                } else if (!z2 && lc9Var2.w1) {
                    lc9Var2.u2 = true;
                    ds7.e().k(99, 512);
                }
                if (i != 0 && lc9Var2.M1 != null) {
                    tv4 tv4Var = lc9Var2.d1;
                    if (tv4Var != null) {
                        ol.r(tv4Var);
                        lc9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        lc9Var2.L1.Y(obtain);
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                    lc9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = lc9Var2.M1;
                    lc9Var2.r1(view3, 0.0f, 0.0f, false);
                    lc9Var2.M1 = null;
                    lc9Var2.u1(view3, null);
                    lc9Var2.O1 = false;
                }
                ed9 ed9Var = lc9Var2.Z0;
                if (ed9Var != null) {
                    ed9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                lc9Var2.J1 = z;
                if (z) {
                    lc9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    ol.u1(((oj9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 16:
                k1a k1aVar = (k1a) obj;
                if (i == 1) {
                    ol.u1(k1aVar.G.getCurrentFocus());
                }
                k1aVar.a();
                return;
            case 17:
                if (i == 0) {
                    b7a b7aVar = (b7a) obj;
                    if (b7aVar.Z1) {
                        b7aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    ol.u1(((d8a) obj).P1.getEditText());
                    return;
                }
                return;
            case 21:
                j9a j9aVar = (j9a) obj;
                if (i == 0) {
                    j9aVar.W = true;
                    j9aVar.invalidate();
                }
                if (i == 1) {
                    j9aVar.W = false;
                    wp wpVar = j9aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) wpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) wpVar.c).cancel();
                        wpVar.c = null;
                    }
                    ol.u1(j9aVar);
                    return;
                }
                return;
            case 22:
                if (i == 0) {
                    fha fhaVar = (fha) obj;
                    if (fhaVar.F != null) {
                        hra hraVar = fhaVar.d;
                        if (hraVar == null || !hraVar.x()) {
                            float f = fhaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                pfc pfcVar = fhaVar.c;
                                if (i6 >= 0) {
                                    pfcVar.A0(0, (int) (-(fhaVar.a0 - fhaVar.Z)), j63.h);
                                    return;
                                } else {
                                    pfcVar.A0(0, (int) Math.ceil(fhaVar.Z - fhaVar.b0), j63.h);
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
    public final void b(androidx.recyclerview.widget.RecyclerView r11, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
