package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class no7 extends yf9 {
    public final byte a;
    public final Object b;

    public no7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        fu8 fu8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((po7) obj).P1.getEditText());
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
                    bm.w1(((eh8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                wq8 wq8Var = (wq8) obj;
                qq8 qq8Var = wq8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i3 = wq8Var.u1;
                    int i4 = wq8Var.r0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && qq8Var.canScrollVertically(1) && (re9Var = (re9) qq8Var.L(0)) != null) {
                        View view2 = re9Var.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            qq8Var.A0(0, view2.getTop() - bm.M(7.0f), null);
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
                    hf9 hf9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        hf9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (hf9Var.getLayoutManager() != null) {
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
                ss8 ss8Var = (ss8) obj;
                if (i == 1) {
                    ss8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        fu8 fu8Var2 = (fu8) ss8Var.getChildAt(i6);
                        if (fu8Var == null || fu8Var2.a > fu8Var.a) {
                            fu8Var = fu8Var2;
                        }
                    }
                    if (fu8Var != null) {
                        ss8Var.G1(fu8Var, true);
                        ss8Var.m3 = false;
                        ss8Var.A0(0, fu8Var.getTop() - ((ss8Var.getMeasuredHeight() - fu8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    ss8Var.H1();
                    return;
                }
                bm.r(ss8Var.n3);
                return;
            case 10:
                if (i == 0) {
                    ((y79) obj).w = false;
                    return;
                }
                return;
            case 12:
                hf9 hf9Var2 = (hf9) obj;
                boolean z2 = hf9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        hf9Var2.u2 = false;
                        dv7.e().k(102, 512);
                    }
                } else if (!z2 && hf9Var2.w1) {
                    hf9Var2.u2 = true;
                    dv7.e().k(101, 512);
                }
                if (i != 0 && hf9Var2.M1 != null) {
                    nw4 nw4Var = hf9Var2.d1;
                    if (nw4Var != null) {
                        bm.r(nw4Var);
                        hf9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        hf9Var2.L1.I(obtain);
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                    hf9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = hf9Var2.M1;
                    hf9Var2.r1(view3, 0.0f, 0.0f, false);
                    hf9Var2.M1 = null;
                    hf9Var2.u1(view3, null);
                    hf9Var2.O1 = false;
                }
                yf9 yf9Var = hf9Var2.Z0;
                if (yf9Var != null) {
                    yf9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                hf9Var2.J1 = z;
                if (z) {
                    hf9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 0) {
                    jl9 jl9Var = (jl9) obj;
                    if (jl9Var.f != null) {
                        int h = (nh0.h(jl9Var.E) - jl9Var.E) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f = jl9Var.x;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    jl9Var.f.B0(i2, 200, t63.h);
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
                    bm.w1(((am9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 18:
                y3a y3aVar = (y3a) obj;
                if (i == 1) {
                    bm.w1(y3aVar.G.getCurrentFocus());
                }
                y3aVar.a();
                return;
            case 19:
                if (i == 0) {
                    q9a q9aVar = (q9a) obj;
                    if (q9aVar.Z1) {
                        q9aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    bm.w1(((raa) obj).P1.getEditText());
                    return;
                }
                return;
            case 23:
                xba xbaVar = (xba) obj;
                if (i == 0) {
                    xbaVar.W = true;
                    xbaVar.invalidate();
                }
                if (i == 1) {
                    xbaVar.W = false;
                    jq jqVar = xbaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jqVar.c).cancel();
                        jqVar.c = null;
                    }
                    bm.w1(xbaVar);
                    return;
                }
                return;
            case 24:
                if (i == 0) {
                    tja tjaVar = (tja) obj;
                    if (tjaVar.F != null) {
                        eua euaVar = tjaVar.d;
                        if (euaVar == null || !euaVar.x()) {
                            float f3 = tjaVar.Z;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                gic gicVar = tjaVar.c;
                                if (i7 >= 0) {
                                    gicVar.A0(0, (int) (-(tjaVar.b0 - tjaVar.a0)), t63.h);
                                    return;
                                } else {
                                    gicVar.A0(0, (int) Math.ceil(tjaVar.a0 - tjaVar.c0), t63.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
