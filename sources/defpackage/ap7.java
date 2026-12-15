package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ap7 extends vg9 {
    public final byte a;
    public final Object b;

    public ap7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        of9 of9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        zu8 zu8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((cp7) obj).P1.getEditText());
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
                    bm.w1(((ai8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                qr8 qr8Var = (qr8) obj;
                kr8 kr8Var = qr8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i3 = qr8Var.u1;
                    int i4 = qr8Var.r0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && kr8Var.canScrollVertically(1) && (of9Var = (of9) kr8Var.M(0)) != null) {
                        View view2 = of9Var.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            kr8Var.B0(0, view2.getTop() - bm.M(7.0f), null);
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
                    eg9 eg9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        eg9Var.B0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (eg9Var.getLayoutManager() != null) {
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
                mt8 mt8Var = (mt8) obj;
                if (i == 1) {
                    mt8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        zu8 zu8Var2 = (zu8) mt8Var.getChildAt(i6);
                        if (zu8Var == null || zu8Var2.a > zu8Var.a) {
                            zu8Var = zu8Var2;
                        }
                    }
                    if (zu8Var != null) {
                        mt8Var.G1(zu8Var, true);
                        mt8Var.m3 = false;
                        mt8Var.B0(0, zu8Var.getTop() - ((mt8Var.getMeasuredHeight() - zu8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    mt8Var.H1();
                    return;
                }
                bm.r(mt8Var.n3);
                return;
            case 10:
                if (i == 0) {
                    ((u89) obj).w = false;
                    return;
                }
                return;
            case 12:
                eg9 eg9Var2 = (eg9) obj;
                boolean z2 = eg9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        eg9Var2.u2 = false;
                        sv7.e().k(102, 512);
                    }
                } else if (!z2 && eg9Var2.w1) {
                    eg9Var2.u2 = true;
                    sv7.e().k(101, 512);
                }
                if (i != 0 && eg9Var2.M1 != null) {
                    bx4 bx4Var = eg9Var2.d1;
                    if (bx4Var != null) {
                        bm.r(bx4Var);
                        eg9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        eg9Var2.L1.y(obtain);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                    eg9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = eg9Var2.M1;
                    eg9Var2.r1(view3, 0.0f, 0.0f, false);
                    eg9Var2.M1 = null;
                    eg9Var2.u1(view3, null);
                    eg9Var2.O1 = false;
                }
                vg9 vg9Var = eg9Var2.Z0;
                if (vg9Var != null) {
                    vg9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                eg9Var2.J1 = z;
                if (z) {
                    eg9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 0) {
                    im9 im9Var = (im9) obj;
                    if (im9Var.h != null) {
                        int h = (oh0.h(im9Var.G) - im9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f = im9Var.E;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    im9Var.h.C0(i2, 200, f73.h);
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
                    bm.w1(((zm9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 18:
                y4a y4aVar = (y4a) obj;
                if (i == 1) {
                    bm.w1(y4aVar.G.getCurrentFocus());
                }
                y4aVar.a();
                return;
            case 19:
                if (i == 0) {
                    raa raaVar = (raa) obj;
                    if (raaVar.Z1) {
                        raaVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    bm.w1(((sba) obj).P1.getEditText());
                    return;
                }
                return;
            case 23:
                yca ycaVar = (yca) obj;
                if (i == 0) {
                    ycaVar.W = true;
                    ycaVar.invalidate();
                }
                if (i == 1) {
                    ycaVar.W = false;
                    kq kqVar = ycaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.w1(ycaVar);
                    return;
                }
                return;
            case 24:
                if (i == 0) {
                    ala alaVar = (ala) obj;
                    if (alaVar.F != null) {
                        jva jvaVar = alaVar.d;
                        if (jvaVar == null || !jvaVar.x()) {
                            float f3 = alaVar.Z;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                yjc yjcVar = alaVar.c;
                                if (i7 >= 0) {
                                    yjcVar.B0(0, (int) (-(alaVar.b0 - alaVar.a0)), f73.h);
                                    return;
                                } else {
                                    yjcVar.B0(0, (int) Math.ceil(alaVar.a0 - alaVar.c0), f73.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
