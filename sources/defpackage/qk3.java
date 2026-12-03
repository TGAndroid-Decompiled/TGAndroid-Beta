package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class qk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final sl3 c;

    public qk3(sl3 sl3Var, boolean z, byte b) {
        this.a = b;
        this.c = sl3Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                sl3 sl3Var = this.c;
                sl3Var.r3.e();
                if (sl3Var.y1 == animator) {
                    rl3[] rl3VarArr = sl3Var.f0;
                    if (this.b) {
                        rl3VarArr[0].a.h1();
                    } else {
                        ol3 ol3Var = rl3VarArr[0].a;
                        if (ol3Var.h1) {
                            ol3Var.h1 = false;
                            ol3Var.O0(false);
                        }
                    }
                    sl3Var.y1 = null;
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
        sl3 sl3Var = this.c;
        switch (b) {
            case 0:
                sl3Var.r3.e();
                if (sl3Var.y1 == animator) {
                    sl3Var.U4(false, true);
                    if (z) {
                        sl3Var.f0[0].a.h1();
                        hk3 hk3Var = sl3Var.F0;
                        if (hk3Var != null) {
                            hk3Var.setVisibility(8);
                        }
                        sl3Var.t3 = true;
                        Activity parentActivity = sl3Var.getParentActivity();
                        i = ((e) sl3Var).classGuid;
                        pl.X2(parentActivity, i);
                        sl3Var.k0.setVisibility(8);
                        kk3 kk3Var = sl3Var.H3;
                        if (kk3Var != null) {
                            kk3Var.setVisibility(8);
                        }
                    } else {
                        sl3Var.u3 = false;
                        zk3 zk3Var = sl3Var.D0;
                        if (zk3Var != null) {
                            zk3Var.setVisibility(8);
                        }
                        fl3 fl3Var = sl3Var.Y;
                        if (fl3Var != null) {
                            fl3Var.d();
                        }
                        zk3 zk3Var2 = sl3Var.D0;
                        if (zk3Var2 != null) {
                            zk3Var2.D0.clear();
                            zk3Var2.K();
                        }
                        ol3 ol3Var = sl3Var.f0[0].a;
                        if (ol3Var.h1) {
                            ol3Var.h1 = false;
                            ol3Var.O0(false);
                        }
                        sl3Var.t3 = false;
                        kk3 kk3Var2 = sl3Var.H3;
                        if (kk3Var2 != null) {
                            kk3Var2.setVisibility(0);
                        }
                    }
                    View view = sl3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (z) {
                        f = 1.0f;
                    }
                    sl3Var.X4(f);
                    sl3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    zk3 zk3Var3 = sl3Var.D0;
                    if (zk3Var3 != null) {
                        zk3Var3.setBackground(null);
                    }
                    sl3Var.y1 = null;
                    return;
                }
                return;
            case 1:
                sl3Var.V3 = null;
                if (!z && (r7Var = sl3Var.n0) != null) {
                    r7Var.setVisibility(8);
                    return;
                }
                return;
            default:
                sl3Var.J = null;
                sl3Var.L = z;
                if (!z && !sl3Var.M) {
                    sl3Var.F0.setVisibility(8);
                }
                if (!z) {
                    sl3Var.W4(0.0f);
                    sl3Var.A3 = pl.M(81.0f);
                } else {
                    sl3Var.A3 = -pl.M(81.0f);
                    sl3Var.W4(-sl3Var.r3());
                }
                while (true) {
                    rl3[] rl3VarArr = sl3Var.f0;
                    if (i2 < rl3VarArr.length) {
                        rl3 rl3Var = rl3VarArr[i2];
                        if (rl3Var != null) {
                            rl3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        View view2 = sl3Var.fragmentView;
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
