package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yf5 b;
    public final xe5 c;

    public qd5(xe5 xe5Var, yf5 yf5Var, byte b) {
        this.a = b;
        this.c = xe5Var;
        this.b = yf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xe5 xe5Var = this.c;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                if (yf5Var.getParent() != null) {
                    xe5Var.b.removeView(yf5Var);
                    return;
                }
                return;
            default:
                if (yf5Var.getParent() != null) {
                    xe5Var.b.removeView(yf5Var);
                    return;
                }
                return;
        }
    }
}
