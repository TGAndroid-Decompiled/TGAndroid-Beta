package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ea5 extends AnimatorListenerAdapter {
    public final byte a;
    public final mc5 b;
    public final lb5 c;

    public ea5(lb5 lb5Var, mc5 mc5Var, byte b) {
        this.a = b;
        this.c = lb5Var;
        this.b = mc5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lb5 lb5Var = this.c;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                if (mc5Var.getParent() != null) {
                    lb5Var.b.removeView(mc5Var);
                    return;
                }
                return;
            default:
                if (mc5Var.getParent() != null) {
                    lb5Var.b.removeView(mc5Var);
                    return;
                }
                return;
        }
    }
}
