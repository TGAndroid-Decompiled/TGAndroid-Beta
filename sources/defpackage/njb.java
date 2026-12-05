package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class njb extends AnimatorListenerAdapter {
    public final byte a;
    public final djb b;

    public njb(djb djbVar, byte b) {
        this.a = b;
        this.b = djbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        djb djbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ujb ujbVar = djbVar.b;
                il9 il9Var = ujbVar.u1;
                if (il9Var != null) {
                    il9Var.b();
                    ujbVar.w.removeView(ujbVar.u1);
                }
                ujbVar.u1 = null;
                ujbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                il9 il9Var2 = djbVar.b.u1;
                if (il9Var2 != null) {
                    il9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
