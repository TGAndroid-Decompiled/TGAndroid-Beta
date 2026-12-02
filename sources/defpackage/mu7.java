package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class mu7 extends fd9 {
    public final byte a;
    public final Object b;

    public mu7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        a aVar;
        View view;
        byte b = this.a;
        jr8 jr8Var = null;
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
                    ol.u1(((ke8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                return;
            case 3:
                bo8 bo8Var = (bo8) obj;
                vn8 vn8Var = bo8Var.h1;
                if (i == 0) {
                    int M = ol.M(13.0f);
                    int i2 = bo8Var.u1;
                    int i3 = bo8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && vn8Var.canScrollVertically(1) && (wb9Var = (wb9) vn8Var.L(0)) != null) {
                        View view2 = wb9Var.a;
                        if (view2.getTop() > ol.M(7.0f)) {
                            vn8Var.A0(0, view2.getTop() - ol.M(7.0f), null);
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
                    mc9 mc9Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        mc9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (mc9Var.getLayoutManager() != null) {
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
                xp8 xp8Var = (xp8) obj;
                if (i == 1) {
                    xp8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        jr8 jr8Var2 = (jr8) xp8Var.getChildAt(i5);
                        if (jr8Var == null || jr8Var2.a > jr8Var.a) {
                            jr8Var = jr8Var2;
                        }
                    }
                    if (jr8Var != null) {
                        xp8Var.G1(jr8Var, true);
                        xp8Var.l3 = false;
                        xp8Var.A0(0, jr8Var.getTop() - ((xp8Var.getMeasuredHeight() - jr8Var.getMeasuredHeight()) / 2), ol.H);
                    }
                    xp8Var.H1();
                    return;
                }
                ol.r(xp8Var.m3);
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
                    ((a59) obj).w = false;
                    return;
                }
                return;
            case 10:
                mc9 mc9Var2 = (mc9) obj;
                boolean z2 = mc9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        mc9Var2.u2 = false;
                        es7.e().k(100, 512);
                    }
                } else if (!z2 && mc9Var2.w1) {
                    mc9Var2.u2 = true;
                    es7.e().k(99, 512);
                }
                if (i != 0 && mc9Var2.M1 != null) {
                    uv4 uv4Var = mc9Var2.d1;
                    if (uv4Var != null) {
                        ol.r(uv4Var);
                        mc9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        mc9Var2.L1.Y(obtain);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    mc9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = mc9Var2.M1;
                    mc9Var2.r1(view3, 0.0f, 0.0f, false);
                    mc9Var2.M1 = null;
                    mc9Var2.u1(view3, null);
                    mc9Var2.O1 = false;
                }
                fd9 fd9Var = mc9Var2.Z0;
                if (fd9Var != null) {
                    fd9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                mc9Var2.J1 = z;
                if (z) {
                    mc9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    ol.u1(((pj9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 16:
                l1a l1aVar = (l1a) obj;
                if (i == 1) {
                    ol.u1(l1aVar.G.getCurrentFocus());
                }
                l1aVar.a();
                return;
            case 17:
                if (i == 0) {
                    c7a c7aVar = (c7a) obj;
                    if (c7aVar.Z1) {
                        c7aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    ol.u1(((e8a) obj).P1.getEditText());
                    return;
                }
                return;
            case 21:
                k9a k9aVar = (k9a) obj;
                if (i == 0) {
                    k9aVar.W = true;
                    k9aVar.invalidate();
                }
                if (i == 1) {
                    k9aVar.W = false;
                    wp wpVar = k9aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) wpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) wpVar.c).cancel();
                        wpVar.c = null;
                    }
                    ol.u1(k9aVar);
                    return;
                }
                return;
            case 22:
                if (i == 0) {
                    gha ghaVar = (gha) obj;
                    if (ghaVar.F != null) {
                        ira iraVar = ghaVar.d;
                        if (iraVar == null || !iraVar.x()) {
                            float f = ghaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                qfc qfcVar = ghaVar.c;
                                if (i6 >= 0) {
                                    qfcVar.A0(0, (int) (-(ghaVar.a0 - ghaVar.Z)), j63.h);
                                    return;
                                } else {
                                    qfcVar.A0(0, (int) Math.ceil(ghaVar.Z - ghaVar.b0), j63.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
