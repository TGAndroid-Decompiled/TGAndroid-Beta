package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class lk7 extends lp9 {
    public final byte a;
    public final Object b;

    public lk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        eo9 eo9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        g39 g39Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                return;
            case 1:
                if (i == 1) {
                    cn.x1(((kw7) obj).S1.getEditText());
                    return;
                }
                return;
            case 2:
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 18:
            case 21:
            case 22:
            default:
                return;
            case 3:
                if (i == 1) {
                    cn.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    cn.x1(((gq8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                wz8 wz8Var = (wz8) obj;
                qz8 qz8Var = wz8Var.k1;
                if (i == 0) {
                    int M = cn.M(13.0f);
                    int i3 = wz8Var.x1;
                    int i4 = wz8Var.u0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && qz8Var.canScrollVertically(1) && (eo9Var = (eo9) qz8Var.N(0)) != null) {
                        View view2 = eo9Var.a;
                        if (view2.getTop() > cn.M(7.0f)) {
                            qz8Var.C0(0, view2.getTop() - cn.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = cn.M(16.0f) + aVar.getBottom();
                    int i5 = (premiumPreviewFragment.j0 > 0.5f ? 1 : (premiumPreviewFragment.j0 == 0.5f ? 0 : -1));
                    uo9 uo9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        uo9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        return;
                    }
                    if (uo9Var.getLayoutManager() != null) {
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
            case 8:
                t19 t19Var = (t19) obj;
                if (i == 1) {
                    t19Var.o3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        g39 g39Var2 = (g39) t19Var.getChildAt(i6);
                        if (g39Var == null || g39Var2.a > g39Var.a) {
                            g39Var = g39Var2;
                        }
                    }
                    if (g39Var != null) {
                        t19Var.H1(g39Var, true);
                        t19Var.o3 = false;
                        t19Var.C0(0, g39Var.getTop() - ((t19Var.getMeasuredHeight() - g39Var.getMeasuredHeight()) / 2), cn.H);
                    }
                    t19Var.I1();
                    return;
                }
                cn.r(t19Var.p3);
                return;
            case 11:
                if (i == 0) {
                    ((kh9) obj).w = false;
                    return;
                }
                return;
            case 13:
                uo9 uo9Var2 = (uo9) obj;
                boolean z2 = uo9Var2.x2;
                if (i == 0) {
                    if (z2) {
                        uo9Var2.x2 = false;
                        j38.e().k(102, 512);
                    }
                } else if (!z2 && uo9Var2.z1) {
                    uo9Var2.x2 = true;
                    j38.e().k(101, 512);
                }
                if (i != 0 && uo9Var2.P1 != null) {
                    k25 k25Var = uo9Var2.g1;
                    if (k25Var != null) {
                        cn.r(k25Var);
                        uo9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        uo9Var2.O1.u(obtain);
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                    uo9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = uo9Var2.P1;
                    uo9Var2.s1(view3, 0.0f, 0.0f, false);
                    uo9Var2.P1 = null;
                    uo9Var2.v1(view3, null);
                    uo9Var2.R1 = false;
                }
                lp9 lp9Var = uo9Var2.c1;
                if (lp9Var != null) {
                    lp9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                uo9Var2.M1 = z;
                if (z) {
                    uo9Var2.N1 = true;
                    return;
                }
                return;
            case 15:
                if (i == 0) {
                    zu9 zu9Var = (zu9) obj;
                    if (zu9Var.h != null) {
                        int h = (zi0.h(zu9Var.J) - zu9Var.J) - ((a.getCurrentActionBarHeight() - cn.M(46.0f)) / 2);
                        float f = zu9Var.H;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    zu9Var.h.D0(i2, 200, m93.h);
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
            case 17:
                if (i == 1) {
                    cn.x1(((rv9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 19:
                gea geaVar = (gea) obj;
                if (i == 1) {
                    cn.x1(geaVar.J.getCurrentFocus());
                }
                geaVar.a();
                return;
            case 20:
                if (i == 0) {
                    cka ckaVar = (cka) obj;
                    if (ckaVar.c2) {
                        ckaVar.c2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 23:
                if (i == 1) {
                    cn.x1(((gla) obj).S1.getEditText());
                    return;
                }
                return;
            case 24:
                mma mmaVar = (mma) obj;
                if (i == 0) {
                    mmaVar.c0 = true;
                    mmaVar.invalidate();
                }
                if (i == 1) {
                    mmaVar.c0 = false;
                    lr lrVar = mmaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) lrVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) lrVar.c).cancel();
                        lrVar.c = null;
                    }
                    cn.x1(mmaVar);
                    return;
                }
                return;
            case 25:
                if (i == 0) {
                    rua ruaVar = (rua) obj;
                    if (ruaVar.I != null) {
                        c5b c5bVar = ruaVar.d;
                        if (c5bVar == null || !c5bVar.x()) {
                            float f3 = ruaVar.c0;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                yuc yucVar = ruaVar.c;
                                if (i7 >= 0) {
                                    yucVar.C0(0, (int) (-(ruaVar.e0 - ruaVar.d0)), m93.h);
                                    return;
                                } else {
                                    yucVar.C0(0, (int) Math.ceil(ruaVar.d0 - ruaVar.f0), m93.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lk7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i) {
    }

    private final void e(RecyclerView recyclerView, int i, int i2) {
    }
}
