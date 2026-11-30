package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cgb extends AnimatorListenerAdapter {
    public final byte a;
    public final sfb b;

    public cgb(sfb sfbVar, byte b) {
        this.a = b;
        this.b = sfbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sfb sfbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jgb jgbVar = sfbVar.b;
                ii9 ii9Var = jgbVar.u1;
                if (ii9Var != null) {
                    ii9Var.b();
                    jgbVar.w.removeView(jgbVar.u1);
                }
                jgbVar.u1 = null;
                jgbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                ii9 ii9Var2 = sfbVar.b.u1;
                if (ii9Var2 != null) {
                    ii9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
