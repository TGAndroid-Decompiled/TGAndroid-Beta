package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class cb8 extends da9 {
    public final byte a;
    public final Object b;

    public cb8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        a aVar;
        View view;
        byte b = this.a;
        ho8 ho8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(((jb8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                wk8 wk8Var = (wk8) obj;
                qk8 qk8Var = wk8Var.l1;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    int i2 = wk8Var.y1;
                    int i3 = wk8Var.t0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && qk8Var.canScrollVertically(1) && (v89Var = (v89) qk8Var.L(0)) != null) {
                        View view2 = v89Var.a;
                        if (view2.getTop() > gl.M(7.0f)) {
                            qk8Var.z0(0, view2.getTop() - gl.M(7.0f), null);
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
                    int M2 = gl.M(16.0f) + aVar.getBottom();
                    int i4 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    l99 l99Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        l99Var.z0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (l99Var.getLayoutManager() != null) {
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
                um8 um8Var = (um8) obj;
                if (i == 1) {
                    um8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        ho8 ho8Var2 = (ho8) um8Var.getChildAt(i5);
                        if (ho8Var == null || ho8Var2.a > ho8Var.a) {
                            ho8Var = ho8Var2;
                        }
                    }
                    if (ho8Var != null) {
                        um8Var.C1(ho8Var, true);
                        um8Var.l3 = false;
                        um8Var.z0(0, ho8Var.getTop() - ((um8Var.getMeasuredHeight() - ho8Var.getMeasuredHeight()) / 2), gl.H);
                    }
                    um8Var.D1();
                    return;
                }
                gl.r(um8Var.m3);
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
                    ((x19) obj).w = false;
                    return;
                }
                return;
            case 9:
                l99 l99Var2 = (l99) obj;
                boolean z2 = l99Var2.u2;
                if (i == 0) {
                    if (z2) {
                        l99Var2.u2 = false;
                        ep7.e().k(100, 512);
                    }
                } else if (!z2 && l99Var2.w1) {
                    l99Var2.u2 = true;
                    ep7.e().k(99, 512);
                }
                if (i != 0 && l99Var2.M1 != null) {
                    zt4 zt4Var = l99Var2.d1;
                    if (zt4Var != null) {
                        gl.r(zt4Var);
                        l99Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        l99Var2.L1.E(obtain);
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                    l99Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = l99Var2.M1;
                    l99Var2.n1(view3, 0.0f, 0.0f, false);
                    l99Var2.M1 = null;
                    l99Var2.q1(view3, null);
                    l99Var2.O1 = false;
                }
                da9 da9Var = l99Var2.Z0;
                if (da9Var != null) {
                    da9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                l99Var2.J1 = z;
                if (z) {
                    l99Var2.K1 = true;
                    return;
                }
                return;
            case 13:
                if (i == 1) {
                    gl.u1(((og9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 15:
                ky9 ky9Var = (ky9) obj;
                if (i == 1) {
                    gl.u1(ky9Var.G.getCurrentFocus());
                }
                ky9Var.a();
                return;
            case 16:
                if (i == 0) {
                    c4a c4aVar = (c4a) obj;
                    if (c4aVar.d2) {
                        c4aVar.d2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    gl.u1(((e5a) obj).T1.getEditText());
                    return;
                }
                return;
            case 20:
                k6a k6aVar = (k6a) obj;
                if (i == 0) {
                    k6aVar.W = true;
                    k6aVar.invalidate();
                }
                if (i == 1) {
                    k6aVar.W = false;
                    kp kpVar = k6aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kpVar.c).cancel();
                        kpVar.c = null;
                    }
                    gl.u1(k6aVar);
                    return;
                }
                return;
            case 21:
                if (i == 0) {
                    gea geaVar = (gea) obj;
                    if (geaVar.F != null) {
                        doa doaVar = geaVar.d;
                        if (doaVar == null || !doaVar.x()) {
                            float f = geaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                hcc hccVar = geaVar.c;
                                if (i6 >= 0) {
                                    hccVar.z0(0, (int) (-(geaVar.a0 - geaVar.Z)), t43.h);
                                    return;
                                } else {
                                    hccVar.z0(0, (int) Math.ceil(geaVar.Z - geaVar.b0), t43.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb8.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
