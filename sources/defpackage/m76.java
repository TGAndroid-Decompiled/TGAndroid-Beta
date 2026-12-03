package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m76 extends AnimatorListenerAdapter {
    public final byte a;
    public final n76 b;
    public final o76 c;

    public m76(o76 o76Var, n76 n76Var, byte b) {
        this.a = b;
        this.c = o76Var;
        this.b = n76Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o76 o76Var = this.c;
        n76 n76Var = this.b;
        switch (b) {
            case 0:
                n76Var.f = null;
                o76Var.a();
                return;
            default:
                n76Var.f = null;
                o76Var.a();
                return;
        }
    }
}
