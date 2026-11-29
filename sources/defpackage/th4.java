package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class th4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final s42 b;

    public th4(s42 s42Var) {
        this.b = s42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                ((fi4) s42Var.d).m0.e();
                return;
            default:
                xl4 xl4Var = s42Var.b;
                xl4Var.setAlpha(1.0f);
                ia9.w0(xl4Var);
                ((fi4) s42Var.d).b.removeView(xl4Var);
                return;
        }
    }

    public th4(s42 s42Var, ia9 ia9Var) {
        this.b = s42Var;
    }
}
