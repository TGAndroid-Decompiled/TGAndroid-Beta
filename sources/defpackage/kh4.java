package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kh4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final w32 b;

    public kh4(w32 w32Var) {
        this.b = w32Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                ((vh4) w32Var.d).m0.e();
                return;
            default:
                pl4 pl4Var = w32Var.b;
                pl4Var.setAlpha(1.0f);
                y99.w0(pl4Var);
                ((vh4) w32Var.d).b.removeView(pl4Var);
                return;
        }
    }

    public kh4(w32 w32Var, y99 y99Var) {
        this.b = w32Var;
    }
}
