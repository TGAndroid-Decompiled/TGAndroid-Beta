package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class emb extends AnimatorListenerAdapter {
    public final byte a;
    public final ulb b;

    public emb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lmb lmbVar = ulbVar.b;
                mo9 mo9Var = lmbVar.x1;
                if (mo9Var != null) {
                    mo9Var.b();
                    lmbVar.w.removeView(lmbVar.x1);
                }
                lmbVar.x1 = null;
                lmbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                mo9 mo9Var2 = ulbVar.b.x1;
                if (mo9Var2 != null) {
                    mo9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
