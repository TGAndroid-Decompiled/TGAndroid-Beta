package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class vk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xl3 c;

    public vk3(xl3 xl3Var, boolean z, byte b) {
        this.a = b;
        this.c = xl3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                xl3 xl3Var = this.c;
                xl3Var.r3.e();
                if (xl3Var.y1 == animator) {
                    wl3[] wl3VarArr = xl3Var.f0;
                    if (this.b) {
                        wl3VarArr[0].a.h1();
                    } else {
                        tl3 tl3Var = wl3VarArr[0].a;
                        if (tl3Var.h1) {
                            tl3Var.h1 = false;
                            tl3Var.P0(false);
                        }
                    }
                    xl3Var.y1 = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        t7 t7Var;
        byte b = this.a;
        int i2 = 0;
        float f = 0.0f;
        boolean z = this.b;
        xl3 xl3Var = this.c;
        switch (b) {
            case 0:
                xl3Var.r3.e();
                if (xl3Var.y1 == animator) {
                    xl3Var.U4(false, true);
                    if (z) {
                        xl3Var.f0[0].a.h1();
                        mk3 mk3Var = xl3Var.F0;
                        if (mk3Var != null) {
                            mk3Var.setVisibility(8);
                        }
                        xl3Var.t3 = true;
                        Activity parentActivity = xl3Var.getParentActivity();
                        i = ((e) xl3Var).classGuid;
                        ul.X2(parentActivity, i);
                        xl3Var.k0.setVisibility(8);
                        pk3 pk3Var = xl3Var.H3;
                        if (pk3Var != null) {
                            pk3Var.setVisibility(8);
                        }
                    } else {
                        xl3Var.u3 = false;
                        el3 el3Var = xl3Var.D0;
                        if (el3Var != null) {
                            el3Var.setVisibility(8);
                        }
                        kl3 kl3Var = xl3Var.Y;
                        if (kl3Var != null) {
                            kl3Var.d();
                        }
                        el3 el3Var2 = xl3Var.D0;
                        if (el3Var2 != null) {
                            el3Var2.D0.clear();
                            el3Var2.L();
                        }
                        tl3 tl3Var = xl3Var.f0[0].a;
                        if (tl3Var.h1) {
                            tl3Var.h1 = false;
                            tl3Var.P0(false);
                        }
                        xl3Var.t3 = false;
                        pk3 pk3Var2 = xl3Var.H3;
                        if (pk3Var2 != null) {
                            pk3Var2.setVisibility(0);
                        }
                    }
                    View view = xl3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    xl3Var.X4(f);
                    xl3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    el3 el3Var3 = xl3Var.D0;
                    if (el3Var3 != null) {
                        el3Var3.setBackground(null);
                    }
                    xl3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                xl3Var.V3 = null;
                if (!z && (t7Var = xl3Var.n0) != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                xl3Var.J = null;
                xl3Var.L = z;
                if (!z && !xl3Var.M) {
                    xl3Var.F0.setVisibility(8);
                }
                if (!z) {
                    xl3Var.W4(0.0f);
                    xl3Var.A3 = ul.M(81.0f);
                } else {
                    xl3Var.A3 = -ul.M(81.0f);
                    xl3Var.W4(-xl3Var.q3());
                }
                while (true) {
                    wl3[] wl3VarArr = xl3Var.f0;
                    if (i2 < wl3VarArr.length) {
                        wl3 wl3Var = wl3VarArr[i2];
                        if (wl3Var != null) {
                            wl3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = xl3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            return;
                        }
                        return;
                    }
                }
                break;
        }
    }
}
