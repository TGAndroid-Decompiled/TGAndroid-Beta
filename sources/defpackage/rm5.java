package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final wm5 b;

    public rm5(wm5 wm5Var, byte b) {
        this.a = b;
        this.b = wm5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wm5 wm5Var = this.b;
        switch (b) {
            case 0:
                wm5Var.b.setVisibility(8);
                wm5Var.I = false;
                wm5Var.J = 0.0f;
                return;
            default:
                wm5Var.e.setVisibility(8);
                return;
        }
    }
}
