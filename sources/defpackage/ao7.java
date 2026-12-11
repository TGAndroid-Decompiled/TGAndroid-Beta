package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ao7 extends pf9 {
    public final byte a;
    public final Object b;

    public ao7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        vt8 vt8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    am.w1(((co7) obj).P1.getEditText());
                    return;
                }
                return;
            case 1:
            case 8:
            case 9:
            case 11:
            case 13:
            case 15:
            case 17:
            case 20:
            case 21:
            default:
                return;
            case 2:
                if (i == 1) {
                    am.w1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 3:
                if (i == 1) {
                    am.w1(((vg8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                mq8 mq8Var = (mq8) obj;
                gq8 gq8Var = mq8Var.h1;
                if (i == 0) {
                    int M = am.M(13.0f);
                    int i3 = mq8Var.u1;
                    int i4 = mq8Var.r0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && gq8Var.canScrollVertically(1) && (ie9Var = (ie9) gq8Var.L(0)) != null) {
                        View view2 = ie9Var.a;
                        if (view2.getTop() > am.M(7.0f)) {
                            gq8Var.A0(0, view2.getTop() - am.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = am.M(16.0f) + aVar.getBottom();
                    int i5 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    ye9 ye9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        ye9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (ye9Var.getLayoutManager() != null) {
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
            case 7:
                is8 is8Var = (is8) obj;
                if (i == 1) {
                    is8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        vt8 vt8Var2 = (vt8) is8Var.getChildAt(i6);
                        if (vt8Var == null || vt8Var2.a > vt8Var.a) {
                            vt8Var = vt8Var2;
                        }
                    }
                    if (vt8Var != null) {
                        is8Var.G1(vt8Var, true);
                        is8Var.m3 = false;
                        is8Var.A0(0, vt8Var.getTop() - ((is8Var.getMeasuredHeight() - vt8Var.getMeasuredHeight()) / 2), am.H);
                    }
                    is8Var.H1();
                    return;
                }
                am.r(is8Var.n3);
                return;
            case 10:
                if (i == 0) {
                    ((o79) obj).w = false;
                    return;
                }
                return;
            case 12:
                ye9 ye9Var2 = (ye9) obj;
                boolean z2 = ye9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        ye9Var2.u2 = false;
                        ru7.e().k(102, 512);
                    }
                } else if (!z2 && ye9Var2.w1) {
                    ye9Var2.u2 = true;
                    ru7.e().k(101, 512);
                }
                if (i != 0 && ye9Var2.M1 != null) {
                    lw4 lw4Var = ye9Var2.d1;
                    if (lw4Var != null) {
                        am.r(lw4Var);
                        ye9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ye9Var2.L1.U(obtain);
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                    ye9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = ye9Var2.M1;
                    ye9Var2.r1(view3, 0.0f, 0.0f, false);
                    ye9Var2.M1 = null;
                    ye9Var2.u1(view3, null);
                    ye9Var2.O1 = false;
                }
                pf9 pf9Var = ye9Var2.Z0;
                if (pf9Var != null) {
                    pf9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                ye9Var2.J1 = z;
                if (z) {
                    ye9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 0) {
                    bl9 bl9Var = (bl9) obj;
                    if (bl9Var.h != null) {
                        int h = (oh0.h(bl9Var.E) - bl9Var.E) - ((a.getCurrentActionBarHeight() - am.M(46.0f)) / 2);
                        float f = bl9Var.x;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    bl9Var.h.B0(i2, 200, r63.h);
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
            case 16:
                if (i == 1) {
                    am.w1(((sl9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 18:
                p3a p3aVar = (p3a) obj;
                if (i == 1) {
                    am.w1(p3aVar.G.getCurrentFocus());
                }
                p3aVar.a();
                return;
            case 19:
                if (i == 0) {
                    i9a i9aVar = (i9a) obj;
                    if (i9aVar.Z1) {
                        i9aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    am.w1(((jaa) obj).P1.getEditText());
                    return;
                }
                return;
            case 23:
                qba qbaVar = (qba) obj;
                if (i == 0) {
                    qbaVar.W = true;
                    qbaVar.invalidate();
                }
                if (i == 1) {
                    qbaVar.W = false;
                    jq jqVar = qbaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jqVar.c).cancel();
                        jqVar.c = null;
                    }
                    am.w1(qbaVar);
                    return;
                }
                return;
            case 24:
                if (i == 0) {
                    mja mjaVar = (mja) obj;
                    if (mjaVar.F != null) {
                        xta xtaVar = mjaVar.d;
                        if (xtaVar == null || !xtaVar.x()) {
                            float f3 = mjaVar.Z;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                whc whcVar = mjaVar.c;
                                if (i7 >= 0) {
                                    whcVar.A0(0, (int) (-(mjaVar.b0 - mjaVar.a0)), r63.h);
                                    return;
                                } else {
                                    whcVar.A0(0, (int) Math.ceil(mjaVar.a0 - mjaVar.c0), r63.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
