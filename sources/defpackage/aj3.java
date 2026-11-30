package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class aj3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final dk3 c;

    public aj3(dk3 dk3Var, boolean z, byte b) {
        this.a = b;
        this.c = dk3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                dk3 dk3Var = this.c;
                dk3Var.r3.e();
                if (dk3Var.y1 == animator) {
                    ck3[] ck3VarArr = dk3Var.f0;
                    if (this.b) {
                        ck3VarArr[0].a.g1();
                    } else {
                        zj3 zj3Var = ck3VarArr[0].a;
                        if (zj3Var.h1) {
                            zj3Var.h1 = false;
                            zj3Var.N0(false);
                        }
                    }
                    dk3Var.y1 = null;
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
        dk3 dk3Var = this.c;
        switch (b) {
            case 0:
                dk3Var.r3.e();
                if (dk3Var.y1 == animator) {
                    dk3Var.T4(false, true);
                    if (z) {
                        dk3Var.f0[0].a.g1();
                        ri3 ri3Var = dk3Var.F0;
                        if (ri3Var != null) {
                            ri3Var.setVisibility(8);
                        }
                        dk3Var.t3 = true;
                        Activity parentActivity = dk3Var.getParentActivity();
                        i = ((e) dk3Var).classGuid;
                        gl.W2(parentActivity, i);
                        dk3Var.k0.setVisibility(8);
                        ui3 ui3Var = dk3Var.H3;
                        if (ui3Var != null) {
                            ui3Var.setVisibility(8);
                        }
                    } else {
                        dk3Var.u3 = false;
                        kj3 kj3Var = dk3Var.D0;
                        if (kj3Var != null) {
                            kj3Var.setVisibility(8);
                        }
                        qj3 qj3Var = dk3Var.Y;
                        if (qj3Var != null) {
                            qj3Var.d();
                        }
                        kj3 kj3Var2 = dk3Var.D0;
                        if (kj3Var2 != null) {
                            kj3Var2.D0.clear();
                            kj3Var2.M();
                        }
                        zj3 zj3Var = dk3Var.f0[0].a;
                        if (zj3Var.h1) {
                            zj3Var.h1 = false;
                            zj3Var.N0(false);
                        }
                        dk3Var.t3 = false;
                        ui3 ui3Var2 = dk3Var.H3;
                        if (ui3Var2 != null) {
                            ui3Var2.setVisibility(0);
                        }
                    }
                    View view = dk3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    dk3Var.W4(f);
                    dk3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    kj3 kj3Var3 = dk3Var.D0;
                    if (kj3Var3 != null) {
                        kj3Var3.setBackground(null);
                    }
                    dk3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                dk3Var.V3 = null;
                if (!z && (r7Var = dk3Var.n0) != null) {
                    r7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                dk3Var.J = null;
                dk3Var.L = z;
                if (!z && !dk3Var.M) {
                    dk3Var.F0.setVisibility(8);
                }
                if (!z) {
                    dk3Var.V4(0.0f);
                    dk3Var.A3 = gl.M(81.0f);
                } else {
                    dk3Var.A3 = -gl.M(81.0f);
                    dk3Var.V4(-dk3Var.q3());
                }
                while (true) {
                    ck3[] ck3VarArr = dk3Var.f0;
                    if (i2 < ck3VarArr.length) {
                        ck3 ck3Var = ck3VarArr[i2];
                        if (ck3Var != null) {
                            ck3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = dk3Var.fragmentView;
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
