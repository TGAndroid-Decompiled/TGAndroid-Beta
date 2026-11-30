package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v32 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final w32 b;

    public v32(w32 w32Var) {
        this.b = w32Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                ((y32) w32Var.d).V.e();
                return;
            default:
                pl4 pl4Var = w32Var.b;
                pl4Var.setAlpha(1.0f);
                y99.w0(pl4Var);
                ((y32) w32Var.d).Y.r.removeView(pl4Var);
                return;
        }
    }

    public v32(w32 w32Var, y99 y99Var) {
        this.b = w32Var;
    }
}
