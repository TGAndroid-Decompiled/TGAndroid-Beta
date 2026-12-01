package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final yc2 b;

    public rc2(yc2 yc2Var, byte b) {
        this.a = b;
        this.b = yc2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yc2 yc2Var = this.b;
        switch (b) {
            case 0:
                yc2Var.Q5.O0 = true;
                yc2Var.invalidate();
                return;
            default:
                yc2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
