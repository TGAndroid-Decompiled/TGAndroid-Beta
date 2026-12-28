package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class di5 extends AnimatorListenerAdapter {
    public final byte a;
    public final lh5 b;
    public final fi5 c;

    public di5(fi5 fi5Var, lh5 lh5Var, byte b) {
        this.a = b;
        this.c = fi5Var;
        this.b = lh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        fi5 fi5Var = this.c;
        lh5 lh5Var = this.b;
        switch (b) {
            case 0:
                fi5Var.R0 = null;
                lh5Var.I = false;
                lh5 lh5Var2 = fi5Var.I;
                if (lh5Var2 != null) {
                    if (lh5Var2.getParent() != null) {
                        fi5Var.removeView(fi5Var.I);
                        fi5Var.I.e();
                    }
                    fi5Var.I = null;
                    return;
                }
                return;
            case 1:
                fi5Var.y.e();
                fi5Var.r = null;
                lh5Var.r = false;
                if (!fi5Var.b) {
                    fi5Var.d();
                    fi5Var.H = null;
                    fi5Var.d = 0L;
                }
                if (fi5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                fi5Var.c = f;
                fi5Var.j();
                fi5Var.g(false);
                if (!fi5Var.b) {
                    fi5Var.o0.setVisibility(8);
                    fi5Var.p0.setVisibility(8);
                    fi5Var.i0.setVisibility(8);
                    fi5Var.j0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (lh5Var.getParent() != null) {
                    fi5Var.removeView(lh5Var);
                    lh5Var.e();
                    return;
                }
                return;
            default:
                if (lh5Var.getParent() != null) {
                    fi5Var.removeView(lh5Var);
                    lh5Var.e();
                    return;
                }
                return;
        }
    }
}
