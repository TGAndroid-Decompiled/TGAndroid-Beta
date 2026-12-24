package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kk4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final y42 b;

    public kk4(y42 y42Var) {
        this.b = y42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                ((vk4) y42Var.d).m0.e();
                return;
            default:
                po4 po4Var = y42Var.b;
                po4Var.setAlpha(1.0f);
                ni9.w0(po4Var);
                ((vk4) y42Var.d).b.removeView(po4Var);
                return;
        }
    }

    public kk4(y42 y42Var, ni9 ni9Var) {
        this.b = y42Var;
    }
}
