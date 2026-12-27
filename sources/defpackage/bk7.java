package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class bk7 extends fp9 {
    public final byte a;
    public final Object b;

    public bk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yn9 yn9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        c39 c39Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                return;
            case 1:
                if (i == 1) {
                    an.x1(((gw7) obj).S1.getEditText());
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
                    an.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    an.x1(((bq8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                sz8 sz8Var = (sz8) obj;
                lz8 lz8Var = sz8Var.k1;
                if (i == 0) {
                    int M = an.M(13.0f);
                    int i3 = sz8Var.x1;
                    int i4 = sz8Var.u0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && lz8Var.canScrollVertically(1) && (yn9Var = (yn9) lz8Var.N(0)) != null) {
                        View view2 = yn9Var.a;
                        if (view2.getTop() > an.M(7.0f)) {
                            lz8Var.C0(0, view2.getTop() - an.M(7.0f), null);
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
                    int M2 = an.M(16.0f) + aVar.getBottom();
                    int i5 = (premiumPreviewFragment.j0 > 0.5f ? 1 : (premiumPreviewFragment.j0 == 0.5f ? 0 : -1));
                    oo9 oo9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        oo9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        return;
                    }
                    if (oo9Var.getLayoutManager() != null) {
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
                q19 q19Var = (q19) obj;
                if (i == 1) {
                    q19Var.o3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        c39 c39Var2 = (c39) q19Var.getChildAt(i6);
                        if (c39Var == null || c39Var2.a > c39Var.a) {
                            c39Var = c39Var2;
                        }
                    }
                    if (c39Var != null) {
                        q19Var.I1(c39Var, true);
                        q19Var.o3 = false;
                        q19Var.C0(0, c39Var.getTop() - ((q19Var.getMeasuredHeight() - c39Var.getMeasuredHeight()) / 2), an.H);
                    }
                    q19Var.J1();
                    return;
                }
                an.r(q19Var.p3);
                return;
            case 11:
                if (i == 0) {
                    ((fh9) obj).w = false;
                    return;
                }
                return;
            case 13:
                oo9 oo9Var2 = (oo9) obj;
                boolean z2 = oo9Var2.x2;
                if (i == 0) {
                    if (z2) {
                        oo9Var2.x2 = false;
                        e38.e().k(102, 512);
                    }
                } else if (!z2 && oo9Var2.z1) {
                    oo9Var2.x2 = true;
                    e38.e().k(101, 512);
                }
                if (i != 0 && oo9Var2.P1 != null) {
                    e25 e25Var = oo9Var2.g1;
                    if (e25Var != null) {
                        an.r(e25Var);
                        oo9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        oo9Var2.O1.P(obtain);
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                    oo9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = oo9Var2.P1;
                    oo9Var2.s1(view3, 0.0f, 0.0f, false);
                    oo9Var2.P1 = null;
                    oo9Var2.v1(view3, null);
                    oo9Var2.R1 = false;
                }
                fp9 fp9Var = oo9Var2.c1;
                if (fp9Var != null) {
                    fp9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                oo9Var2.M1 = z;
                if (z) {
                    oo9Var2.N1 = true;
                    return;
                }
                return;
            case 15:
                if (i == 0) {
                    uu9 uu9Var = (uu9) obj;
                    if (uu9Var.h != null) {
                        int h = (wi0.h(uu9Var.J) - uu9Var.J) - ((a.getCurrentActionBarHeight() - an.M(46.0f)) / 2);
                        float f = uu9Var.H;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    uu9Var.h.D0(i2, 200, d93.h);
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
                    an.x1(((mv9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 19:
                yda ydaVar = (yda) obj;
                if (i == 1) {
                    an.x1(ydaVar.J.getCurrentFocus());
                }
                ydaVar.a();
                return;
            case 20:
                if (i == 0) {
                    vja vjaVar = (vja) obj;
                    if (vjaVar.c2) {
                        vjaVar.c2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 23:
                if (i == 1) {
                    an.x1(((yka) obj).S1.getEditText());
                    return;
                }
                return;
            case 24:
                ema emaVar = (ema) obj;
                if (i == 0) {
                    emaVar.c0 = true;
                    emaVar.invalidate();
                }
                if (i == 1) {
                    emaVar.c0 = false;
                    jr jrVar = emaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jrVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jrVar.c).cancel();
                        jrVar.c = null;
                    }
                    an.x1(emaVar);
                    return;
                }
                return;
            case 25:
                if (i == 0) {
                    jua juaVar = (jua) obj;
                    if (juaVar.I != null) {
                        u4b u4bVar = juaVar.d;
                        if (u4bVar == null || !u4bVar.x()) {
                            float f3 = juaVar.b0;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                cee ceeVar = juaVar.c;
                                if (i7 >= 0) {
                                    ceeVar.C0(0, (int) (-(juaVar.d0 - juaVar.c0)), d93.h);
                                    return;
                                } else {
                                    ceeVar.C0(0, (int) Math.ceil(juaVar.c0 - juaVar.e0), d93.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i) {
    }

    private final void e(RecyclerView recyclerView, int i, int i2) {
    }
}
