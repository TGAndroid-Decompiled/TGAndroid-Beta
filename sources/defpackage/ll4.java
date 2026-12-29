package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ll4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final z42 b;

    public ll4(z42 z42Var) {
        this.b = z42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((vl4) z42Var.d).p0.e();
                return;
            default:
                lp4 lp4Var = z42Var.b;
                lp4Var.setAlpha(1.0f);
                nh9.w0(lp4Var);
                ((vl4) z42Var.d).b.removeView(lp4Var);
                return;
        }
    }

    public ll4(z42 z42Var, nh9 nh9Var) {
        this.b = z42Var;
    }
}
