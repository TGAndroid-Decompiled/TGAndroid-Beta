package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class jc8 extends kb9 {
    public final byte a;
    public final Object b;

    public jc8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        a aVar;
        View view;
        byte b = this.a;
        pp8 pp8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hl.u1(((qc8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                gm8 gm8Var = (gm8) obj;
                am8 am8Var = gm8Var.l1;
                if (i == 0) {
                    int M = hl.M(13.0f);
                    int i2 = gm8Var.y1;
                    int i3 = gm8Var.t0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && am8Var.canScrollVertically(1) && (ba9Var = (ba9) am8Var.L(0)) != null) {
                        View view2 = ba9Var.a;
                        if (view2.getTop() > hl.M(7.0f)) {
                            am8Var.z0(0, view2.getTop() - hl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = hl.M(16.0f) + aVar.getBottom();
                    int i4 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    ra9 ra9Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        ra9Var.z0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (ra9Var.getLayoutManager() != null) {
                        view = premiumPreviewFragment.a.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null && view.getTop() < 0) {
                        premiumPreviewFragment.a.z0(0, view.getTop(), null);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                co8 co8Var = (co8) obj;
                if (i == 1) {
                    co8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        pp8 pp8Var2 = (pp8) co8Var.getChildAt(i5);
                        if (pp8Var == null || pp8Var2.a > pp8Var.a) {
                            pp8Var = pp8Var2;
                        }
                    }
                    if (pp8Var != null) {
                        co8Var.C1(pp8Var, true);
                        co8Var.l3 = false;
                        co8Var.z0(0, pp8Var.getTop() - ((co8Var.getMeasuredHeight() - pp8Var.getMeasuredHeight()) / 2), hl.H);
                    }
                    co8Var.D1();
                    return;
                }
                hl.r(co8Var.m3);
                return;
            case 5:
            case 6:
            case 8:
            case 10:
            case 11:
            case 12:
            case 14:
            case 17:
            case 18:
            default:
                return;
            case 7:
                if (i == 0) {
                    ((f39) obj).w = false;
                    return;
                }
                return;
            case 9:
                ra9 ra9Var2 = (ra9) obj;
                boolean z2 = ra9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        ra9Var2.u2 = false;
                        lq7.e().k(100, 512);
                    }
                } else if (!z2 && ra9Var2.w1) {
                    ra9Var2.u2 = true;
                    lq7.e().k(99, 512);
                }
                if (i != 0 && ra9Var2.M1 != null) {
                    eu4 eu4Var = ra9Var2.d1;
                    if (eu4Var != null) {
                        hl.r(eu4Var);
                        ra9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ra9Var2.L1.F(obtain);
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                    ra9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = ra9Var2.M1;
                    ra9Var2.n1(view3, 0.0f, 0.0f, false);
                    ra9Var2.M1 = null;
                    ra9Var2.q1(view3, null);
                    ra9Var2.O1 = false;
                }
                kb9 kb9Var = ra9Var2.Z0;
                if (kb9Var != null) {
                    kb9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                ra9Var2.J1 = z;
                if (z) {
                    ra9Var2.K1 = true;
                    return;
                }
                return;
            case 13:
                if (i == 1) {
                    hl.u1(((vh9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 15:
                rz9 rz9Var = (rz9) obj;
                if (i == 1) {
                    hl.u1(rz9Var.G.getCurrentFocus());
                }
                rz9Var.a();
                return;
            case 16:
                if (i == 0) {
                    j5a j5aVar = (j5a) obj;
                    if (j5aVar.d2) {
                        j5aVar.d2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    hl.u1(((l6a) obj).T1.getEditText());
                    return;
                }
                return;
            case 20:
                r7a r7aVar = (r7a) obj;
                if (i == 0) {
                    r7aVar.W = true;
                    r7aVar.invalidate();
                }
                if (i == 1) {
                    r7aVar.W = false;
                    kp kpVar = r7aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kpVar.c).cancel();
                        kpVar.c = null;
                    }
                    hl.u1(r7aVar);
                    return;
                }
                return;
            case 21:
                if (i == 0) {
                    mfa mfaVar = (mfa) obj;
                    if (mfaVar.F != null) {
                        kpa kpaVar = mfaVar.d;
                        if (kpaVar == null || !kpaVar.x()) {
                            float f = mfaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                odc odcVar = mfaVar.c;
                                if (i6 >= 0) {
                                    odcVar.z0(0, (int) (-(mfaVar.a0 - mfaVar.Z)), v43.h);
                                    return;
                                } else {
                                    odcVar.z0(0, (int) Math.ceil(mfaVar.Z - mfaVar.b0), v43.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc8.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
