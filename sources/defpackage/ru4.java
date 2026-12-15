package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ru4 extends AnimatorListenerAdapter {
    public final byte a;
    public final su4 b;

    public ru4(su4 su4Var, byte b) {
        this.a = b;
        this.b = su4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        su4 su4Var = this.b;
        switch (b) {
            case 0:
                uv7.f(su4Var.r.a).j(su4Var.f);
                su4Var.requestLayout();
                return;
            default:
                su4Var.d = null;
                su4Var.a = null;
                su4Var.b = false;
                return;
        }
    }
}
