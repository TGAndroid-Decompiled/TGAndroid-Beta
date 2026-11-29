package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n56 extends AnimatorListenerAdapter {
    public final byte a;
    public final o56 b;
    public final p56 c;

    public n56(p56 p56Var, o56 o56Var, byte b) {
        this.a = b;
        this.c = p56Var;
        this.b = o56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p56 p56Var = this.c;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                o56Var.f = null;
                p56Var.a();
                return;
            default:
                o56Var.f = null;
                p56Var.a();
                return;
        }
    }
}
