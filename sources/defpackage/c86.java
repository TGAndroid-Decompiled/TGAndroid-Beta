package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c86 extends AnimatorListenerAdapter {
    public final byte a;
    public final d86 b;
    public final e86 c;

    public c86(e86 e86Var, d86 d86Var, byte b) {
        this.a = b;
        this.c = e86Var;
        this.b = d86Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e86 e86Var = this.c;
        d86 d86Var = this.b;
        switch (b) {
            case 0:
                d86Var.f = null;
                e86Var.a();
                return;
            default:
                d86Var.f = null;
                e86Var.a();
                return;
        }
    }
}
