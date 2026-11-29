package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k06 extends AnimatorListenerAdapter {
    public final byte a;
    public final t06 b;

    public k06(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.Z1.setTranslationY(0.0f);
                return;
            default:
                t06Var.c2 = false;
                t06Var.Z1.setTranslationY(0.0f);
                t06Var.j0();
                return;
        }
    }
}
