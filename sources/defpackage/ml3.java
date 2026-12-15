package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ml3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final om3 c;

    public ml3(om3 om3Var, boolean z, byte b) {
        this.a = b;
        this.c = om3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                om3 om3Var = this.c;
                om3Var.r3.e();
                if (om3Var.y1 == animator) {
                    nm3[] nm3VarArr = om3Var.f0;
                    if (this.b) {
                        nm3VarArr[0].a.h1();
                    } else {
                        km3 km3Var = nm3VarArr[0].a;
                        if (km3Var.h1) {
                            km3Var.h1 = false;
                            km3Var.Q0(false);
                        }
                    }
                    om3Var.y1 = null;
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
        om3 om3Var = this.c;
        switch (b) {
            case 0:
                om3Var.r3.e();
                if (om3Var.y1 == animator) {
                    om3Var.V4(false, true);
                    if (z) {
                        om3Var.f0[0].a.h1();
                        dl3 dl3Var = om3Var.F0;
                        if (dl3Var != null) {
                            dl3Var.setVisibility(8);
                        }
                        om3Var.t3 = true;
                        Activity parentActivity = om3Var.getParentActivity();
                        i = ((e) om3Var).classGuid;
                        bm.Y2(parentActivity, i);
                        om3Var.k0.setVisibility(8);
                        gl3 gl3Var = om3Var.H3;
                        if (gl3Var != null) {
                            gl3Var.setVisibility(8);
                        }
                    } else {
                        om3Var.u3 = false;
                        vl3 vl3Var = om3Var.D0;
                        if (vl3Var != null) {
                            vl3Var.setVisibility(8);
                        }
                        bm3 bm3Var = om3Var.Y;
                        if (bm3Var != null) {
                            bm3Var.d();
                        }
                        vl3 vl3Var2 = om3Var.D0;
                        if (vl3Var2 != null) {
                            vl3Var2.D0.clear();
                            vl3Var2.L();
                        }
                        km3 km3Var = om3Var.f0[0].a;
                        if (km3Var.h1) {
                            km3Var.h1 = false;
                            km3Var.Q0(false);
                        }
                        om3Var.t3 = false;
                        gl3 gl3Var2 = om3Var.H3;
                        if (gl3Var2 != null) {
                            gl3Var2.setVisibility(0);
                        }
                    }
                    View view = om3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    om3Var.Y4(f);
                    om3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    vl3 vl3Var3 = om3Var.D0;
                    if (vl3Var3 != null) {
                        vl3Var3.setBackground(null);
                    }
                    om3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                om3Var.V3 = null;
                if (!z && (t7Var = om3Var.n0) != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                om3Var.J = null;
                om3Var.L = z;
                if (!z && !om3Var.M) {
                    om3Var.F0.setVisibility(8);
                }
                if (!z) {
                    om3Var.X4(0.0f);
                    om3Var.A3 = bm.M(81.0f);
                } else {
                    om3Var.A3 = -bm.M(81.0f);
                    om3Var.X4(-om3Var.r3());
                }
                while (true) {
                    nm3[] nm3VarArr = om3Var.f0;
                    if (i2 < nm3VarArr.length) {
                        nm3 nm3Var = nm3VarArr[i2];
                        if (nm3Var != null) {
                            nm3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = om3Var.fragmentView;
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
