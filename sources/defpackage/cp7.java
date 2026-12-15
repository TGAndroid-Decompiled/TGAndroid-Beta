package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class cp7 extends xg9 {
    public final byte a;
    public final Object b;

    public cp7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        qf9 qf9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        bv8 bv8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((ep7) obj).P1.getEditText());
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
                    bm.w1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 3:
                if (i == 1) {
                    bm.w1(((ci8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                sr8 sr8Var = (sr8) obj;
                mr8 mr8Var = sr8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i3 = sr8Var.u1;
                    int i4 = sr8Var.r0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && mr8Var.canScrollVertically(1) && (qf9Var = (qf9) mr8Var.M(0)) != null) {
                        View view2 = qf9Var.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            mr8Var.B0(0, view2.getTop() - bm.M(7.0f), null);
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
                    int M2 = bm.M(16.0f) + aVar.getBottom();
                    int i5 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    gg9 gg9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        gg9Var.B0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (gg9Var.getLayoutManager() != null) {
                        view = premiumPreviewFragment.a.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null && view.getTop() < 0) {
                        premiumPreviewFragment.a.B0(0, view.getTop(), null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ot8 ot8Var = (ot8) obj;
                if (i == 1) {
                    ot8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        bv8 bv8Var2 = (bv8) ot8Var.getChildAt(i6);
                        if (bv8Var == null || bv8Var2.a > bv8Var.a) {
                            bv8Var = bv8Var2;
                        }
                    }
                    if (bv8Var != null) {
                        ot8Var.G1(bv8Var, true);
                        ot8Var.m3 = false;
                        ot8Var.B0(0, bv8Var.getTop() - ((ot8Var.getMeasuredHeight() - bv8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    ot8Var.H1();
                    return;
                }
                bm.r(ot8Var.n3);
                return;
            case 10:
                if (i == 0) {
                    ((w89) obj).w = false;
                    return;
                }
                return;
            case 12:
                gg9 gg9Var2 = (gg9) obj;
                boolean z2 = gg9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        gg9Var2.u2 = false;
                        uv7.e().k(102, 512);
                    }
                } else if (!z2 && gg9Var2.w1) {
                    gg9Var2.u2 = true;
                    uv7.e().k(101, 512);
                }
                if (i != 0 && gg9Var2.M1 != null) {
                    dx4 dx4Var = gg9Var2.d1;
                    if (dx4Var != null) {
                        bm.r(dx4Var);
                        gg9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        gg9Var2.L1.y(obtain);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                    gg9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = gg9Var2.M1;
                    gg9Var2.r1(view3, 0.0f, 0.0f, false);
                    gg9Var2.M1 = null;
                    gg9Var2.u1(view3, null);
                    gg9Var2.O1 = false;
                }
                xg9 xg9Var = gg9Var2.Z0;
                if (xg9Var != null) {
                    xg9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                gg9Var2.J1 = z;
                if (z) {
                    gg9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 0) {
                    km9 km9Var = (km9) obj;
                    if (km9Var.h != null) {
                        int h = (oh0.h(km9Var.G) - km9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f = km9Var.E;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    km9Var.h.C0(i2, 200, f73.h);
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
                    bm.w1(((bn9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 18:
                a5a a5aVar = (a5a) obj;
                if (i == 1) {
                    bm.w1(a5aVar.G.getCurrentFocus());
                }
                a5aVar.a();
                return;
            case 19:
                if (i == 0) {
                    taa taaVar = (taa) obj;
                    if (taaVar.Z1) {
                        taaVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    bm.w1(((uba) obj).P1.getEditText());
                    return;
                }
                return;
            case 23:
                ada adaVar = (ada) obj;
                if (i == 0) {
                    adaVar.W = true;
                    adaVar.invalidate();
                }
                if (i == 1) {
                    adaVar.W = false;
                    kq kqVar = adaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.w1(adaVar);
                    return;
                }
                return;
            case 24:
                if (i == 0) {
                    cla claVar = (cla) obj;
                    if (claVar.F != null) {
                        lva lvaVar = claVar.d;
                        if (lvaVar == null || !lvaVar.x()) {
                            float f3 = claVar.Z;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                akc akcVar = claVar.c;
                                if (i7 >= 0) {
                                    akcVar.B0(0, (int) (-(claVar.b0 - claVar.a0)), f73.h);
                                    return;
                                } else {
                                    akcVar.B0(0, (int) Math.ceil(claVar.a0 - claVar.c0), f73.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
