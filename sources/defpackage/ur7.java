package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ur7 extends na9 {
    public final byte a;
    public final Object b;

    public ur7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        e99 e99Var;
        a aVar;
        View view;
        byte b = this.a;
        po8 po8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hm.t1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    hm.t1(((sb8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                return;
            case 3:
                gl8 gl8Var = (gl8) obj;
                al8 al8Var = gl8Var.l1;
                if (i == 0) {
                    int L = hm.L(13.0f);
                    int i2 = gl8Var.y1;
                    int i3 = gl8Var.t0;
                    if (((i2 - i3) - L) + i3 < a.getCurrentActionBarHeight() && al8Var.canScrollVertically(1) && (e99Var = (e99) al8Var.L(0)) != null) {
                        View view2 = e99Var.a;
                        if (view2.getTop() > hm.L(7.0f)) {
                            al8Var.y0(0, view2.getTop() - hm.L(7.0f), null);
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
                    int L2 = hm.L(16.0f) + aVar.getBottom();
                    int i4 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    u99 u99Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        u99Var.y0(0, premiumPreviewFragment.d0 - L2, null);
                        return;
                    }
                    if (u99Var.getLayoutManager() != null) {
                        view = premiumPreviewFragment.a.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null && view.getTop() < 0) {
                        premiumPreviewFragment.a.y0(0, view.getTop(), null);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                dn8 dn8Var = (dn8) obj;
                if (i == 1) {
                    dn8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        po8 po8Var2 = (po8) dn8Var.getChildAt(i5);
                        if (po8Var == null || po8Var2.a > po8Var.a) {
                            po8Var = po8Var2;
                        }
                    }
                    if (po8Var != null) {
                        dn8Var.B1(po8Var, true);
                        dn8Var.l3 = false;
                        dn8Var.y0(0, po8Var.getTop() - ((dn8Var.getMeasuredHeight() - po8Var.getMeasuredHeight()) / 2), hm.H);
                    }
                    dn8Var.C1();
                    return;
                }
                hm.r(dn8Var.m3);
                return;
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case 13:
            case 17:
            case 18:
            default:
                return;
            case 8:
                if (i == 0) {
                    ((g29) obj).w = false;
                    return;
                }
                return;
            case 10:
                u99 u99Var2 = (u99) obj;
                boolean z2 = u99Var2.u2;
                if (i == 0) {
                    if (z2) {
                        u99Var2.u2 = false;
                        op7.e().k(100, 512);
                    }
                } else if (!z2 && u99Var2.w1) {
                    u99Var2.u2 = true;
                    op7.e().k(99, 512);
                }
                if (i != 0 && u99Var2.M1 != null) {
                    eu4 eu4Var = u99Var2.d1;
                    if (eu4Var != null) {
                        hm.r(eu4Var);
                        u99Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        u99Var2.L1.F(obtain);
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    u99Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = u99Var2.M1;
                    u99Var2.m1(view3, 0.0f, 0.0f, false);
                    u99Var2.M1 = null;
                    u99Var2.p1(view3, null);
                    u99Var2.O1 = false;
                }
                na9 na9Var = u99Var2.Z0;
                if (na9Var != null) {
                    na9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                u99Var2.J1 = z;
                if (z) {
                    u99Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    hm.t1(((yg9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 15:
                sy9 sy9Var = (sy9) obj;
                if (i == 1) {
                    hm.t1(sy9Var.G.getCurrentFocus());
                }
                sy9Var.a();
                return;
            case 16:
                if (i == 0) {
                    k4a k4aVar = (k4a) obj;
                    if (k4aVar.d2) {
                        k4aVar.d2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                if (i == 1) {
                    hm.t1(((l5a) obj).T1.getEditText());
                    return;
                }
                return;
            case 20:
                r6a r6aVar = (r6a) obj;
                if (i == 0) {
                    r6aVar.W = true;
                    r6aVar.invalidate();
                }
                if (i == 1) {
                    r6aVar.W = false;
                    kq kqVar = r6aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    hm.t1(r6aVar);
                    return;
                }
                return;
            case 21:
                if (i == 0) {
                    mea meaVar = (mea) obj;
                    if (meaVar.F != null) {
                        moa moaVar = meaVar.d;
                        if (moaVar == null || !moaVar.x()) {
                            float f = meaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                scc sccVar = meaVar.c;
                                if (i6 >= 0) {
                                    sccVar.y0(0, (int) (-(meaVar.a0 - meaVar.Z)), r53.h);
                                    return;
                                } else {
                                    sccVar.y0(0, (int) Math.ceil(meaVar.Z - meaVar.b0), r53.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
