package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ve5 extends AnimatorListenerAdapter {
    public final byte a;
    public final af5 b;

    public ve5(af5 af5Var, byte b) {
        this.a = b;
        this.b = af5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        af5 af5Var = this.b;
        switch (b) {
            case 0:
                af5Var.b.setVisibility(8);
                af5Var.F = false;
                af5Var.G = 0.0f;
                return;
            default:
                af5Var.e.setVisibility(8);
                return;
        }
    }
}
