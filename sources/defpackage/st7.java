package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class st7 extends lc9 {
    public final byte a;
    public final Object b;

    public st7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ab9 ab9Var;
        a aVar;
        View view;
        byte b = this.a;
        qq8 qq8Var = null;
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
                    gl.u1(((qd8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                return;
            case 3:
                in8 in8Var = (in8) obj;
                cn8 cn8Var = in8Var.h1;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    int i2 = in8Var.u1;
                    int i3 = in8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && cn8Var.canScrollVertically(1) && (ab9Var = (ab9) cn8Var.L(0)) != null) {
                        View view2 = ab9Var.a;
                        if (view2.getTop() > gl.M(7.0f)) {
                            cn8Var.A0(0, view2.getTop() - gl.M(7.0f), null);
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
                    qb9 qb9Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        qb9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (qb9Var.getLayoutManager() != null) {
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
                ep8 ep8Var = (ep8) obj;
                if (i == 1) {
                    ep8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        qq8 qq8Var2 = (qq8) ep8Var.getChildAt(i5);
                        if (qq8Var == null || qq8Var2.a > qq8Var.a) {
                            qq8Var = qq8Var2;
                        }
                    }
                    if (qq8Var != null) {
                        ep8Var.F1(qq8Var, true);
                        ep8Var.l3 = false;
                        ep8Var.A0(0, qq8Var.getTop() - ((ep8Var.getMeasuredHeight() - qq8Var.getMeasuredHeight()) / 2), gl.H);
                    }
                    ep8Var.G1();
                    return;
                }
                gl.r(ep8Var.m3);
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
                    ((e49) obj).w = false;
                    return;
                }
                return;
            case 10:
                qb9 qb9Var2 = (qb9) obj;
                boolean z2 = qb9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        qb9Var2.u2 = false;
                        kr7.e().k(100, 512);
                    }
                } else if (!z2 && qb9Var2.w1) {
                    qb9Var2.u2 = true;
                    kr7.e().k(99, 512);
                }
                if (i != 0 && qb9Var2.M1 != null) {
                    av4 av4Var = qb9Var2.d1;
                    if (av4Var != null) {
                        gl.r(av4Var);
                        qb9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        qb9Var2.L1.W(obtain);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                    qb9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = qb9Var2.M1;
                    qb9Var2.q1(view3, 0.0f, 0.0f, false);
                    qb9Var2.M1 = null;
                    qb9Var2.t1(view3, null);
                    qb9Var2.O1 = false;
                }
                lc9 lc9Var = qb9Var2.Z0;
                if (lc9Var != null) {
                    lc9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                qb9Var2.J1 = z;
                if (z) {
                    qb9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    gl.u1(((wi9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 16:
                r0a r0aVar = (r0a) obj;
                if (i == 1) {
                    gl.u1(r0aVar.G.getCurrentFocus());
                }
                r0aVar.a();
                return;
            case 17:
                if (i == 0) {
                    i6a i6aVar = (i6a) obj;
                    if (i6aVar.Z1) {
                        i6aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    gl.u1(((l7a) obj).P1.getEditText());
                    return;
                }
                return;
            case 21:
                r8a r8aVar = (r8a) obj;
                if (i == 0) {
                    r8aVar.W = true;
                    r8aVar.invalidate();
                }
                if (i == 1) {
                    r8aVar.W = false;
                    jp jpVar = r8aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jpVar.c).cancel();
                        jpVar.c = null;
                    }
                    gl.u1(r8aVar);
                    return;
                }
                return;
            case 22:
                if (i == 0) {
                    nga ngaVar = (nga) obj;
                    if (ngaVar.F != null) {
                        oqa oqaVar = ngaVar.d;
                        if (oqaVar == null || !oqaVar.x()) {
                            float f = ngaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                qec qecVar = ngaVar.c;
                                if (i6 >= 0) {
                                    qecVar.A0(0, (int) (-(ngaVar.a0 - ngaVar.Z)), q53.h);
                                    return;
                                } else {
                                    qecVar.A0(0, (int) Math.ceil(ngaVar.Z - ngaVar.b0), q53.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
