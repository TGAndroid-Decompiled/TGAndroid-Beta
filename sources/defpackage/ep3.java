package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ep3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final gq3 c;

    public ep3(gq3 gq3Var, boolean z, byte b) {
        this.a = b;
        this.c = gq3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                gq3 gq3Var = this.c;
                gq3Var.u3.e();
                if (gq3Var.B1 == animator) {
                    fq3[] fq3VarArr = gq3Var.i0;
                    if (this.b) {
                        fq3VarArr[0].a.i1();
                    } else {
                        cq3 cq3Var = fq3VarArr[0].a;
                        if (cq3Var.k1) {
                            cq3Var.k1 = false;
                            cq3Var.R0(false);
                        }
                    }
                    gq3Var.B1 = null;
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
        gq3 gq3Var = this.c;
        switch (b) {
            case 0:
                gq3Var.u3.e();
                if (gq3Var.B1 == animator) {
                    gq3Var.c5(false, true);
                    if (z) {
                        gq3Var.i0[0].a.i1();
                        vo3 vo3Var = gq3Var.I0;
                        if (vo3Var != null) {
                            vo3Var.setVisibility(8);
                        }
                        gq3Var.w3 = true;
                        Activity parentActivity = gq3Var.getParentActivity();
                        i = ((e) gq3Var).classGuid;
                        cn.Z2(parentActivity, i);
                        gq3Var.n0.setVisibility(8);
                        yo3 yo3Var = gq3Var.K3;
                        if (yo3Var != null) {
                            yo3Var.setVisibility(8);
                        }
                    } else {
                        gq3Var.x3 = false;
                        np3 np3Var = gq3Var.G0;
                        if (np3Var != null) {
                            np3Var.setVisibility(8);
                        }
                        tp3 tp3Var = gq3Var.b0;
                        if (tp3Var != null) {
                            tp3Var.d();
                        }
                        np3 np3Var2 = gq3Var.G0;
                        if (np3Var2 != null) {
                            np3Var2.G0.clear();
                            np3Var2.L();
                        }
                        cq3 cq3Var = gq3Var.i0[0].a;
                        if (cq3Var.k1) {
                            cq3Var.k1 = false;
                            cq3Var.R0(false);
                        }
                        gq3Var.w3 = false;
                        yo3 yo3Var2 = gq3Var.K3;
                        if (yo3Var2 != null) {
                            yo3Var2.setVisibility(0);
                        }
                    }
                    View view = gq3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    gq3Var.f5(f);
                    gq3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    np3 np3Var3 = gq3Var.G0;
                    if (np3Var3 != null) {
                        np3Var3.setBackground(null);
                    }
                    gq3Var.B1 = null;
                    return;
                }
                return;
            case 1:
                gq3Var.Y3 = null;
                if (!z && (t7Var = gq3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                gq3Var.M = null;
                gq3Var.O = z;
                if (!z && !gq3Var.P) {
                    gq3Var.I0.setVisibility(8);
                }
                if (!z) {
                    gq3Var.e5(0.0f);
                    gq3Var.D3 = cn.M(81.0f);
                } else {
                    gq3Var.D3 = -cn.M(81.0f);
                    gq3Var.e5(-gq3Var.y3());
                }
                while (true) {
                    fq3[] fq3VarArr = gq3Var.i0;
                    if (i2 < fq3VarArr.length) {
                        fq3 fq3Var = fq3VarArr[i2];
                        if (fq3Var != null) {
                            fq3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = gq3Var.fragmentView;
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
