package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class md2 extends AnimatorListenerAdapter {
    public final byte a;
    public final td2 b;

    public md2(td2 td2Var, byte b) {
        this.a = b;
        this.b = td2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        td2 td2Var = this.b;
        switch (b) {
            case 0:
                td2Var.S5.O0 = true;
                td2Var.invalidate();
                return;
            default:
                td2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
