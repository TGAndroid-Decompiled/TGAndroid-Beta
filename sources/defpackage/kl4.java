package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kl4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final y42 b;

    public kl4(y42 y42Var) {
        this.b = y42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                ((ul4) y42Var.d).p0.e();
                return;
            default:
                kp4 kp4Var = y42Var.b;
                kp4Var.setAlpha(1.0f);
                vf9.w0(kp4Var);
                ((ul4) y42Var.d).b.removeView(kp4Var);
                return;
        }
    }

    public kl4(y42 y42Var, vf9 vf9Var) {
        this.b = y42Var;
    }
}
