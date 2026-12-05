package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class to4 extends AnimatorListenerAdapter {
    public final byte a;
    public final zo4 b;

    public to4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                zo4Var.a.c(false, true);
                return;
            default:
                zo4Var.y = null;
                return;
        }
    }
}
