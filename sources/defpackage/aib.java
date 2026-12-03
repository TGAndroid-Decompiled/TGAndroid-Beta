package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class aib extends AnimatorListenerAdapter {
    public final byte a;
    public final qhb b;

    public aib(qhb qhbVar, byte b) {
        this.a = b;
        this.b = qhbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qhb qhbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hib hibVar = qhbVar.b;
                ck9 ck9Var = hibVar.u1;
                if (ck9Var != null) {
                    ck9Var.b();
                    hibVar.w.removeView(hibVar.u1);
                }
                hibVar.u1 = null;
                hibVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                ck9 ck9Var2 = qhbVar.b.u1;
                if (ck9Var2 != null) {
                    ck9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
