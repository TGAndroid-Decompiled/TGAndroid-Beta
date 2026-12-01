package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class vt7 extends oc9 {
    public final byte a;
    public final Object b;

    public vt7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        db9 db9Var;
        a aVar;
        View view;
        byte b = this.a;
        tq8 tq8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    gl.u1(((td8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                return;
            case 3:
                ln8 ln8Var = (ln8) obj;
                fn8 fn8Var = ln8Var.h1;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    int i2 = ln8Var.u1;
                    int i3 = ln8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && fn8Var.canScrollVertically(1) && (db9Var = (db9) fn8Var.L(0)) != null) {
                        View view2 = db9Var.a;
                        if (view2.getTop() > gl.M(7.0f)) {
                            fn8Var.A0(0, view2.getTop() - gl.M(7.0f), null);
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
                    int M2 = gl.M(16.0f) + aVar.getBottom();
                    int i4 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    tb9 tb9Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        tb9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (tb9Var.getLayoutManager() != null) {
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
                hp8 hp8Var = (hp8) obj;
                if (i == 1) {
                    hp8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        tq8 tq8Var2 = (tq8) hp8Var.getChildAt(i5);
                        if (tq8Var == null || tq8Var2.a > tq8Var.a) {
                            tq8Var = tq8Var2;
                        }
                    }
                    if (tq8Var != null) {
                        hp8Var.F1(tq8Var, true);
                        hp8Var.l3 = false;
                        hp8Var.A0(0, tq8Var.getTop() - ((hp8Var.getMeasuredHeight() - tq8Var.getMeasuredHeight()) / 2), gl.H);
                    }
                    hp8Var.G1();
                    return;
                }
                gl.r(hp8Var.m3);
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
                    ((h49) obj).w = false;
                    return;
                }
                return;
            case 10:
                tb9 tb9Var2 = (tb9) obj;
                boolean z2 = tb9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        tb9Var2.u2 = false;
                        nr7.e().k(100, 512);
                    }
                } else if (!z2 && tb9Var2.w1) {
                    tb9Var2.u2 = true;
                    nr7.e().k(99, 512);
                }
                if (i != 0 && tb9Var2.M1 != null) {
                    bv4 bv4Var = tb9Var2.d1;
                    if (bv4Var != null) {
                        gl.r(bv4Var);
                        tb9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        tb9Var2.L1.W(obtain);
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                    tb9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = tb9Var2.M1;
                    tb9Var2.q1(view3, 0.0f, 0.0f, false);
                    tb9Var2.M1 = null;
                    tb9Var2.t1(view3, null);
                    tb9Var2.O1 = false;
                }
                oc9 oc9Var = tb9Var2.Z0;
                if (oc9Var != null) {
                    oc9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                tb9Var2.J1 = z;
                if (z) {
                    tb9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    gl.u1(((zi9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 16:
                t0a t0aVar = (t0a) obj;
                if (i == 1) {
                    gl.u1(t0aVar.G.getCurrentFocus());
                }
                t0aVar.a();
                return;
            case 17:
                if (i == 0) {
                    l6a l6aVar = (l6a) obj;
                    if (l6aVar.Z1) {
                        l6aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    gl.u1(((o7a) obj).P1.getEditText());
                    return;
                }
                return;
            case 21:
                u8a u8aVar = (u8a) obj;
                if (i == 0) {
                    u8aVar.W = true;
                    u8aVar.invalidate();
                }
                if (i == 1) {
                    u8aVar.W = false;
                    jp jpVar = u8aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jpVar.c).cancel();
                        jpVar.c = null;
                    }
                    gl.u1(u8aVar);
                    return;
                }
                return;
            case 22:
                if (i == 0) {
                    qga qgaVar = (qga) obj;
                    if (qgaVar.F != null) {
                        rqa rqaVar = qgaVar.d;
                        if (rqaVar == null || !rqaVar.x()) {
                            float f = qgaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                tec tecVar = qgaVar.c;
                                if (i6 >= 0) {
                                    tecVar.A0(0, (int) (-(qgaVar.a0 - qgaVar.Z)), q53.h);
                                    return;
                                } else {
                                    tecVar.A0(0, (int) Math.ceil(qgaVar.Z - qgaVar.b0), q53.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
