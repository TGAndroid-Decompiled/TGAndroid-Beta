package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o02 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final x02 c;

    public o02(x02 x02Var, boolean z, byte b) {
        this.a = b;
        this.c = x02Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        x02 x02Var = this.c;
        switch (b) {
            case 0:
                s12 s12Var = x02Var.e;
                if (!z) {
                    s12Var.B3.setVisibility(8);
                    M = 0;
                } else {
                    s12Var.u3.setVisibility(8);
                    M = hl.M(36.0f);
                }
                for (int i = 0; i < s12Var.u2.size(); i++) {
                    ((o22) s12Var.u2.valueAt(i)).setMeasureOffsetY(M);
                }
                if (x02Var.a == animator) {
                    x02Var.a = null;
                    return;
                }
                return;
            default:
                s12 s12Var2 = x02Var.e;
                s12Var2.y3 = z;
                if (!z) {
                    s12Var2.z3.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                s12 s12Var = this.c.e;
                if (this.b) {
                    s12Var.B3.setAlpha(0.0f);
                    s12Var.B3.setVisibility(0);
                    int M = hl.M(36.0f);
                    for (int i = 0; i < s12Var.u2.size(); i++) {
                        ((o22) s12Var.u2.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                s12Var.u3.setAlpha(0.0f);
                s12Var.u3.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
