package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ue2 extends AnimatorListenerAdapter {
    public final byte a;
    public final bf2 b;

    public ue2(bf2 bf2Var, byte b) {
        this.a = b;
        this.b = bf2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bf2 bf2Var = this.b;
        switch (b) {
            case 0:
                bf2Var.W5.O0 = true;
                bf2Var.invalidate();
                return;
            default:
                bf2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
