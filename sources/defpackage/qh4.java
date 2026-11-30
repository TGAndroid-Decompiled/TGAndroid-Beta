package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qh4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final w32 b;

    public qh4(w32 w32Var) {
        this.b = w32Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                ((ci4) w32Var.d).m0.e();
                return;
            default:
                ul4 ul4Var = w32Var.b;
                ul4Var.setAlpha(1.0f);
                fb9.w0(ul4Var);
                ((ci4) w32Var.d).b.removeView(ul4Var);
                return;
        }
    }

    public qh4(w32 w32Var, fb9 fb9Var) {
        this.b = w32Var;
    }
}
