package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s66 extends AnimatorListenerAdapter {
    public final byte a;
    public final t66 b;
    public final u66 c;

    public s66(u66 u66Var, t66 t66Var, byte b) {
        this.a = b;
        this.c = u66Var;
        this.b = t66Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u66 u66Var = this.c;
        t66 t66Var = this.b;
        switch (b) {
            case 0:
                t66Var.f = null;
                u66Var.a();
                return;
            default:
                t66Var.f = null;
                u66Var.a();
                return;
        }
    }
}
