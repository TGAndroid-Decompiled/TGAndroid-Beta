package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ei5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fi5 b;

    public ei5(fi5 fi5Var, byte b) {
        this.a = b;
        this.b = fi5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fi5 fi5Var = this.b;
        switch (b) {
            case 0:
                fi5Var.R0 = null;
                fi5Var.H.I = false;
                lh5 lh5Var = fi5Var.I;
                if (lh5Var != null) {
                    if (lh5Var.getParent() != null) {
                        fi5Var.removeView(fi5Var.I);
                        fi5Var.I.e();
                    }
                    fi5Var.I = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                fi5Var.N0 = null;
                fi5Var.M0 = 0.0f;
                fi5Var.invalidate();
                return;
            default:
                fi5Var.F0 = null;
                fi5Var.C0 = 1.0f;
                fi5Var.v0 = 0.0f;
                fi5Var.w0 = 0.0f;
                fi5Var.invalidate();
                return;
        }
    }
}
