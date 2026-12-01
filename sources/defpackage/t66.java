package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t66 extends AnimatorListenerAdapter {
    public final byte a;
    public final u66 b;
    public final v66 c;

    public t66(v66 v66Var, u66 u66Var, byte b) {
        this.a = b;
        this.c = v66Var;
        this.b = u66Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v66 v66Var = this.c;
        u66 u66Var = this.b;
        switch (b) {
            case 0:
                u66Var.f = null;
                v66Var.a();
                return;
            default:
                u66Var.f = null;
                v66Var.a();
                return;
        }
    }
}
