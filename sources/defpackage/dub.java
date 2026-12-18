package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dub extends AnimatorListenerAdapter {
    public final byte a;
    public final ttb b;

    public dub(ttb ttbVar, byte b) {
        this.a = b;
        this.b = ttbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ttb ttbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                kub kubVar = ttbVar.b;
                nu9 nu9Var = kubVar.x1;
                if (nu9Var != null) {
                    nu9Var.b();
                    kubVar.w.removeView(kubVar.x1);
                }
                kubVar.x1 = null;
                kubVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                nu9 nu9Var2 = ttbVar.b.x1;
                if (nu9Var2 != null) {
                    nu9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
