package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class qr7 extends ke9 {
    public final byte a;
    public final Object b;

    public qr7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        dd9 dd9Var;
        a aVar;
        View view;
        byte b = this.a;
        ss8 ss8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 1) {
                    pl.v1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    pl.v1(((sf8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                jp8 jp8Var = (jp8) obj;
                dp8 dp8Var = jp8Var.h1;
                if (i == 0) {
                    int M = pl.M(13.0f);
                    int i2 = jp8Var.u1;
                    int i3 = jp8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && dp8Var.canScrollVertically(1) && (dd9Var = (dd9) dp8Var.L(0)) != null) {
                        View view2 = dd9Var.a;
                        if (view2.getTop() > pl.M(7.0f)) {
                            dp8Var.A0(0, view2.getTop() - pl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = pl.M(16.0f) + aVar.getBottom();
                    int i4 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    td9 td9Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        td9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (td9Var.getLayoutManager() != null) {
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
            case 6:
                gr8 gr8Var = (gr8) obj;
                if (i == 1) {
                    gr8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        ss8 ss8Var2 = (ss8) gr8Var.getChildAt(i5);
                        if (ss8Var == null || ss8Var2.a > ss8Var.a) {
                            ss8Var = ss8Var2;
                        }
                    }
                    if (ss8Var != null) {
                        gr8Var.F1(ss8Var, true);
                        gr8Var.l3 = false;
                        gr8Var.A0(0, ss8Var.getTop() - ((gr8Var.getMeasuredHeight() - ss8Var.getMeasuredHeight()) / 2), pl.H);
                    }
                    gr8Var.G1();
                    return;
                }
                pl.r(gr8Var.m3);
                return;
            case 7:
            case 8:
            case 10:
            case 12:
            case 13:
            case 14:
            case 16:
            case 19:
            case 20:
            default:
                return;
            case 9:
                if (i == 0) {
                    ((j69) obj).w = false;
                    return;
                }
                return;
            case 11:
                td9 td9Var2 = (td9) obj;
                boolean z2 = td9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        td9Var2.u2 = false;
                        rt7.e().k(102, 512);
                    }
                } else if (!z2 && td9Var2.w1) {
                    td9Var2.u2 = true;
                    rt7.e().k(101, 512);
                }
                if (i != 0 && td9Var2.M1 != null) {
                    dw4 dw4Var = td9Var2.d1;
                    if (dw4Var != null) {
                        pl.r(dw4Var);
                        td9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        td9Var2.L1.E(obtain);
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    td9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = td9Var2.M1;
                    td9Var2.q1(view3, 0.0f, 0.0f, false);
                    td9Var2.M1 = null;
                    td9Var2.t1(view3, null);
                    td9Var2.O1 = false;
                }
                ke9 ke9Var = td9Var2.Z0;
                if (ke9Var != null) {
                    ke9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                td9Var2.J1 = z;
                if (z) {
                    td9Var2.K1 = true;
                    return;
                }
                return;
            case 15:
                if (i == 1) {
                    pl.v1(((vk9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 17:
                r2a r2aVar = (r2a) obj;
                if (i == 1) {
                    pl.v1(r2aVar.G.getCurrentFocus());
                }
                r2aVar.a();
                return;
            case 18:
                if (i == 0) {
                    k8a k8aVar = (k8a) obj;
                    if (k8aVar.Z1) {
                        k8aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    pl.v1(((l9a) obj).P1.getEditText());
                    return;
                }
                return;
            case 22:
                raa raaVar = (raa) obj;
                if (i == 0) {
                    raaVar.W = true;
                    raaVar.invalidate();
                }
                if (i == 1) {
                    raaVar.W = false;
                    xp xpVar = raaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) xpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) xpVar.c).cancel();
                        xpVar.c = null;
                    }
                    pl.v1(raaVar);
                    return;
                }
                return;
            case 23:
                if (i == 0) {
                    nia niaVar = (nia) obj;
                    if (niaVar.F != null) {
                        usa usaVar = niaVar.d;
                        if (usaVar == null || !usaVar.x()) {
                            float f = niaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                fhc fhcVar = niaVar.c;
                                if (i6 >= 0) {
                                    fhcVar.A0(0, (int) (-(niaVar.a0 - niaVar.Z)), j63.h);
                                    return;
                                } else {
                                    fhcVar.A0(0, (int) Math.ceil(niaVar.Z - niaVar.b0), j63.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
