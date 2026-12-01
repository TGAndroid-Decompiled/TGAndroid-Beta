package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final sd5 b;

    public nd5(sd5 sd5Var, byte b) {
        this.a = b;
        this.b = sd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sd5 sd5Var = this.b;
        switch (b) {
            case 0:
                sd5Var.b.setVisibility(8);
                sd5Var.F = false;
                sd5Var.G = 0.0f;
                return;
            default:
                sd5Var.e.setVisibility(8);
                return;
        }
    }
}
