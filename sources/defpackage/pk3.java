package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class pk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final rl3 c;

    public pk3(rl3 rl3Var, boolean z, byte b) {
        this.a = b;
        this.c = rl3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                rl3 rl3Var = this.c;
                rl3Var.r3.e();
                if (rl3Var.y1 == animator) {
                    ql3[] ql3VarArr = rl3Var.f0;
                    if (this.b) {
                        ql3VarArr[0].a.h1();
                    } else {
                        nl3 nl3Var = ql3VarArr[0].a;
                        if (nl3Var.h1) {
                            nl3Var.h1 = false;
                            nl3Var.O0(false);
                        }
                    }
                    rl3Var.y1 = null;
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
        r7 r7Var;
        byte b = this.a;
        int i2 = 0;
        float f = 0.0f;
        boolean z = this.b;
        rl3 rl3Var = this.c;
        switch (b) {
            case 0:
                rl3Var.r3.e();
                if (rl3Var.y1 == animator) {
                    rl3Var.U4(false, true);
                    if (z) {
                        rl3Var.f0[0].a.h1();
                        gk3 gk3Var = rl3Var.F0;
                        if (gk3Var != null) {
                            gk3Var.setVisibility(8);
                        }
                        rl3Var.t3 = true;
                        Activity parentActivity = rl3Var.getParentActivity();
                        i = ((e) rl3Var).classGuid;
                        ol.W2(parentActivity, i);
                        rl3Var.k0.setVisibility(8);
                        jk3 jk3Var = rl3Var.H3;
                        if (jk3Var != null) {
                            jk3Var.setVisibility(8);
                        }
                    } else {
                        rl3Var.u3 = false;
                        yk3 yk3Var = rl3Var.D0;
                        if (yk3Var != null) {
                            yk3Var.setVisibility(8);
                        }
                        el3 el3Var = rl3Var.Y;
                        if (el3Var != null) {
                            el3Var.d();
                        }
                        yk3 yk3Var2 = rl3Var.D0;
                        if (yk3Var2 != null) {
                            yk3Var2.D0.clear();
                            yk3Var2.K();
                        }
                        nl3 nl3Var = rl3Var.f0[0].a;
                        if (nl3Var.h1) {
                            nl3Var.h1 = false;
                            nl3Var.O0(false);
                        }
                        rl3Var.t3 = false;
                        jk3 jk3Var2 = rl3Var.H3;
                        if (jk3Var2 != null) {
                            jk3Var2.setVisibility(0);
                        }
                    }
                    View view = rl3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    rl3Var.X4(f);
                    rl3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    yk3 yk3Var3 = rl3Var.D0;
                    if (yk3Var3 != null) {
                        yk3Var3.setBackground(null);
                    }
                    rl3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                rl3Var.V3 = null;
                if (!z && (r7Var = rl3Var.n0) != null) {
                    r7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                rl3Var.J = null;
                rl3Var.L = z;
                if (!z && !rl3Var.M) {
                    rl3Var.F0.setVisibility(8);
                }
                if (!z) {
                    rl3Var.W4(0.0f);
                    rl3Var.A3 = ol.M(81.0f);
                } else {
                    rl3Var.A3 = -ol.M(81.0f);
                    rl3Var.W4(-rl3Var.r3());
                }
                while (true) {
                    ql3[] ql3VarArr = rl3Var.f0;
                    if (i2 < ql3VarArr.length) {
                        ql3 ql3Var = ql3VarArr[i2];
                        if (ql3Var != null) {
                            ql3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = rl3Var.fragmentView;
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
