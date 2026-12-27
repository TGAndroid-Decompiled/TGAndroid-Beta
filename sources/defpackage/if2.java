package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class if2 extends AnimatorListenerAdapter {
    public final byte a;
    public final wf2 b;

    public if2(wf2 wf2Var, byte b) {
        this.a = b;
        this.b = wf2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wf2 wf2Var = this.b;
        switch (b) {
            case 0:
                wf2Var.W5.O0 = true;
                wf2Var.invalidate();
                return;
            default:
                wf2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
