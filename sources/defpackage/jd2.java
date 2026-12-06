package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jd2 extends AnimatorListenerAdapter {
    public final byte a;
    public final qd2 b;

    public jd2(qd2 qd2Var, byte b) {
        this.a = b;
        this.b = qd2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qd2 qd2Var = this.b;
        switch (b) {
            case 0:
                qd2Var.S5.O0 = true;
                qd2Var.invalidate();
                return;
            default:
                qd2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
