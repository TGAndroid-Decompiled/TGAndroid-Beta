package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ok4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final e52 b;

    public ok4(e52 e52Var) {
        this.b = e52Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e52 e52Var = this.b;
        switch (b) {
            case 0:
                ((zk4) e52Var.d).m0.e();
                return;
            default:
                ro4 ro4Var = e52Var.b;
                ro4Var.setAlpha(1.0f);
                sg9.w0(ro4Var);
                ((zk4) e52Var.d).b.removeView(ro4Var);
                return;
        }
    }

    public ok4(e52 e52Var, sg9 sg9Var) {
        this.b = e52Var;
    }
}
