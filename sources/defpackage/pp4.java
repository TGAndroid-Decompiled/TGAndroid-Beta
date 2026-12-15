package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final up4 b;

    public pp4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                up4Var.a.c(false, true);
                return;
            default:
                up4Var.y = null;
                return;
        }
    }
}
