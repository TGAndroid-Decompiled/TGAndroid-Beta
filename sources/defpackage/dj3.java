package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class dj3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final gk3 c;

    public dj3(gk3 gk3Var, boolean z, byte b) {
        this.a = b;
        this.c = gk3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                gk3 gk3Var = this.c;
                gk3Var.r3.e();
                if (gk3Var.y1 == animator) {
                    fk3[] fk3VarArr = gk3Var.f0;
                    if (this.b) {
                        fk3VarArr[0].a.g1();
                    } else {
                        ck3 ck3Var = fk3VarArr[0].a;
                        if (ck3Var.h1) {
                            ck3Var.h1 = false;
                            ck3Var.N0(false);
                        }
                    }
                    gk3Var.y1 = null;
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
        gk3 gk3Var = this.c;
        switch (b) {
            case 0:
                gk3Var.r3.e();
                if (gk3Var.y1 == animator) {
                    gk3Var.T4(false, true);
                    if (z) {
                        gk3Var.f0[0].a.g1();
                        ui3 ui3Var = gk3Var.F0;
                        if (ui3Var != null) {
                            ui3Var.setVisibility(8);
                        }
                        gk3Var.t3 = true;
                        Activity parentActivity = gk3Var.getParentActivity();
                        i = ((e) gk3Var).classGuid;
                        hl.W2(parentActivity, i);
                        gk3Var.k0.setVisibility(8);
                        xi3 xi3Var = gk3Var.H3;
                        if (xi3Var != null) {
                            xi3Var.setVisibility(8);
                        }
                    } else {
                        gk3Var.u3 = false;
                        mj3 mj3Var = gk3Var.D0;
                        if (mj3Var != null) {
                            mj3Var.setVisibility(8);
                        }
                        sj3 sj3Var = gk3Var.Y;
                        if (sj3Var != null) {
                            sj3Var.d();
                        }
                        mj3 mj3Var2 = gk3Var.D0;
                        if (mj3Var2 != null) {
                            mj3Var2.D0.clear();
                            mj3Var2.M();
                        }
                        ck3 ck3Var = gk3Var.f0[0].a;
                        if (ck3Var.h1) {
                            ck3Var.h1 = false;
                            ck3Var.N0(false);
                        }
                        gk3Var.t3 = false;
                        xi3 xi3Var2 = gk3Var.H3;
                        if (xi3Var2 != null) {
                            xi3Var2.setVisibility(0);
                        }
                    }
                    View view = gk3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    gk3Var.W4(f);
                    gk3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    mj3 mj3Var3 = gk3Var.D0;
                    if (mj3Var3 != null) {
                        mj3Var3.setBackground(null);
                    }
                    gk3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                gk3Var.V3 = null;
                if (!z && (r7Var = gk3Var.n0) != null) {
                    r7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                gk3Var.J = null;
                gk3Var.L = z;
                if (!z && !gk3Var.M) {
                    gk3Var.F0.setVisibility(8);
                }
                if (!z) {
                    gk3Var.V4(0.0f);
                    gk3Var.A3 = hl.M(81.0f);
                } else {
                    gk3Var.A3 = -hl.M(81.0f);
                    gk3Var.V4(-gk3Var.q3());
                }
                while (true) {
                    fk3[] fk3VarArr = gk3Var.f0;
                    if (i2 < fk3VarArr.length) {
                        fk3 fk3Var = fk3VarArr[i2];
                        if (fk3Var != null) {
                            fk3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = gk3Var.fragmentView;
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
