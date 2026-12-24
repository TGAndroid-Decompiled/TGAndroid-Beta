package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class eq7 extends si9 {
    public final byte a;
    public final Object b;

    public eq7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lh9 lh9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        sw8 sw8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.x1(((gq7) obj).P1.getEditText());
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
                    bm.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 3:
                if (i == 1) {
                    bm.x1(((rj8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                it8 it8Var = (it8) obj;
                ct8 ct8Var = it8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i3 = it8Var.u1;
                    int i4 = it8Var.r0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && ct8Var.canScrollVertically(1) && (lh9Var = (lh9) ct8Var.N(0)) != null) {
                        View view2 = lh9Var.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            ct8Var.C0(0, view2.getTop() - bm.M(7.0f), null);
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
                    bi9 bi9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        bi9Var.C0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (bi9Var.getLayoutManager() != null) {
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
            case 7:
                fv8 fv8Var = (fv8) obj;
                if (i == 1) {
                    fv8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        sw8 sw8Var2 = (sw8) fv8Var.getChildAt(i6);
                        if (sw8Var == null || sw8Var2.a > sw8Var.a) {
                            sw8Var = sw8Var2;
                        }
                    }
                    if (sw8Var != null) {
                        fv8Var.H1(sw8Var, true);
                        fv8Var.l3 = false;
                        fv8Var.C0(0, sw8Var.getTop() - ((fv8Var.getMeasuredHeight() - sw8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    fv8Var.I1();
                    return;
                }
                bm.r(fv8Var.m3);
                return;
            case 10:
                if (i == 0) {
                    ((qa9) obj).w = false;
                    return;
                }
                return;
            case 12:
                bi9 bi9Var2 = (bi9) obj;
                boolean z2 = bi9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        bi9Var2.u2 = false;
                        xw7.e().k(102, 512);
                    }
                } else if (!z2 && bi9Var2.w1) {
                    bi9Var2.u2 = true;
                    xw7.e().k(101, 512);
                }
                if (i != 0 && bi9Var2.M1 != null) {
                    ix4 ix4Var = bi9Var2.d1;
                    if (ix4Var != null) {
                        bm.r(ix4Var);
                        bi9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        bi9Var2.L1.P(obtain);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    bi9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = bi9Var2.M1;
                    bi9Var2.s1(view3, 0.0f, 0.0f, false);
                    bi9Var2.M1 = null;
                    bi9Var2.v1(view3, null);
                    bi9Var2.O1 = false;
                }
                si9 si9Var = bi9Var2.Z0;
                if (si9Var != null) {
                    si9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                bi9Var2.J1 = z;
                if (z) {
                    bi9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 0) {
                    ho9 ho9Var = (ho9) obj;
                    if (ho9Var.h != null) {
                        int h = (oh0.h(ho9Var.G) - ho9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f = ho9Var.E;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    ho9Var.h.D0(i2, 200, a73.h);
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
                    bm.x1(((yo9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 18:
                w6a w6aVar = (w6a) obj;
                if (i == 1) {
                    bm.x1(w6aVar.G.getCurrentFocus());
                }
                w6aVar.a();
                return;
            case 19:
                if (i == 0) {
                    oca ocaVar = (oca) obj;
                    if (ocaVar.Z1) {
                        ocaVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    bm.x1(((pda) obj).P1.getEditText());
                    return;
                }
                return;
            case 23:
                wea weaVar = (wea) obj;
                if (i == 0) {
                    weaVar.W = true;
                    weaVar.invalidate();
                }
                if (i == 1) {
                    weaVar.W = false;
                    kq kqVar = weaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.x1(weaVar);
                    return;
                }
                return;
            case 24:
                if (i == 0) {
                    bna bnaVar = (bna) obj;
                    if (bnaVar.F != null) {
                        kxa kxaVar = bnaVar.d;
                        if (kxaVar == null || !kxaVar.x()) {
                            float f3 = bnaVar.Z;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                pmc pmcVar = bnaVar.c;
                                if (i7 >= 0) {
                                    pmcVar.C0(0, (int) (-(bnaVar.b0 - bnaVar.a0)), a73.h);
                                    return;
                                } else {
                                    pmcVar.C0(0, (int) Math.ceil(bnaVar.a0 - bnaVar.c0), a73.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
