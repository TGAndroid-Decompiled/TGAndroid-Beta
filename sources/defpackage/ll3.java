package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ll3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final nm3 c;

    public ll3(nm3 nm3Var, boolean z, byte b) {
        this.a = b;
        this.c = nm3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                nm3 nm3Var = this.c;
                nm3Var.r3.e();
                if (nm3Var.y1 == animator) {
                    mm3[] mm3VarArr = nm3Var.f0;
                    if (this.b) {
                        mm3VarArr[0].a.h1();
                    } else {
                        jm3 jm3Var = mm3VarArr[0].a;
                        if (jm3Var.h1) {
                            jm3Var.h1 = false;
                            jm3Var.Q0(false);
                        }
                    }
                    nm3Var.y1 = null;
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
        nm3 nm3Var = this.c;
        switch (b) {
            case 0:
                nm3Var.r3.e();
                if (nm3Var.y1 == animator) {
                    nm3Var.V4(false, true);
                    if (z) {
                        nm3Var.f0[0].a.h1();
                        cl3 cl3Var = nm3Var.F0;
                        if (cl3Var != null) {
                            cl3Var.setVisibility(8);
                        }
                        nm3Var.t3 = true;
                        Activity parentActivity = nm3Var.getParentActivity();
                        i = ((e) nm3Var).classGuid;
                        bm.Y2(parentActivity, i);
                        nm3Var.k0.setVisibility(8);
                        fl3 fl3Var = nm3Var.H3;
                        if (fl3Var != null) {
                            fl3Var.setVisibility(8);
                        }
                    } else {
                        nm3Var.u3 = false;
                        ul3 ul3Var = nm3Var.D0;
                        if (ul3Var != null) {
                            ul3Var.setVisibility(8);
                        }
                        am3 am3Var = nm3Var.Y;
                        if (am3Var != null) {
                            am3Var.d();
                        }
                        ul3 ul3Var2 = nm3Var.D0;
                        if (ul3Var2 != null) {
                            ul3Var2.D0.clear();
                            ul3Var2.L();
                        }
                        jm3 jm3Var = nm3Var.f0[0].a;
                        if (jm3Var.h1) {
                            jm3Var.h1 = false;
                            jm3Var.Q0(false);
                        }
                        nm3Var.t3 = false;
                        fl3 fl3Var2 = nm3Var.H3;
                        if (fl3Var2 != null) {
                            fl3Var2.setVisibility(0);
                        }
                    }
                    View view = nm3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    nm3Var.Y4(f);
                    nm3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    ul3 ul3Var3 = nm3Var.D0;
                    if (ul3Var3 != null) {
                        ul3Var3.setBackground(null);
                    }
                    nm3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                nm3Var.V3 = null;
                if (!z && (t7Var = nm3Var.n0) != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                nm3Var.J = null;
                nm3Var.L = z;
                if (!z && !nm3Var.M) {
                    nm3Var.F0.setVisibility(8);
                }
                if (!z) {
                    nm3Var.X4(0.0f);
                    nm3Var.A3 = bm.M(81.0f);
                } else {
                    nm3Var.A3 = -bm.M(81.0f);
                    nm3Var.X4(-nm3Var.r3());
                }
                while (true) {
                    mm3[] mm3VarArr = nm3Var.f0;
                    if (i2 < mm3VarArr.length) {
                        mm3 mm3Var = mm3VarArr[i2];
                        if (mm3Var != null) {
                            mm3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = nm3Var.fragmentView;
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
