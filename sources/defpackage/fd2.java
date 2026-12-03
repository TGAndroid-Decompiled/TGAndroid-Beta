package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fd2 extends AnimatorListenerAdapter {
    public final byte a;
    public final md2 b;

    public fd2(md2 md2Var, byte b) {
        this.a = b;
        this.b = md2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        md2 md2Var = this.b;
        switch (b) {
            case 0:
                md2Var.T5.O0 = true;
                md2Var.invalidate();
                return;
            default:
                md2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
