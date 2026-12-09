package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class od2 extends AnimatorListenerAdapter {
    public final byte a;
    public final vd2 b;

    public od2(vd2 vd2Var, byte b) {
        this.a = b;
        this.b = vd2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vd2 vd2Var = this.b;
        switch (b) {
            case 0:
                vd2Var.S5.O0 = true;
                vd2Var.invalidate();
                return;
            default:
                vd2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
