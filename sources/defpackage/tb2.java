package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tb2 extends AnimatorListenerAdapter {
    public final byte a;
    public final hc2 b;

    public tb2(hc2 hc2Var, byte b) {
        this.a = b;
        this.b = hc2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hc2 hc2Var = this.b;
        switch (b) {
            case 0:
                hc2Var.W5.O0 = true;
                hc2Var.invalidate();
                return;
            default:
                hc2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
