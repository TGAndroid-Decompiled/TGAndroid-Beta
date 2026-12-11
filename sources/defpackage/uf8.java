package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final wf8 b;

    public uf8(wf8 wf8Var, byte b) {
        this.a = b;
        this.b = wf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wf8 wf8Var = this.b;
        switch (b) {
            case 0:
                wf8Var.s = null;
                return;
            default:
                wf8Var.w = null;
                return;
        }
    }
}
