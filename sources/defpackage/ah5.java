package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ah5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fh5 b;

    public ah5(fh5 fh5Var, byte b) {
        this.a = b;
        this.b = fh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fh5 fh5Var = this.b;
        switch (b) {
            case 0:
                fh5Var.b.setVisibility(8);
                fh5Var.F = false;
                fh5Var.G = 0.0f;
                return;
            default:
                fh5Var.e.setVisibility(8);
                return;
        }
    }
}
