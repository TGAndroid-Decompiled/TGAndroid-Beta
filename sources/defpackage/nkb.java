package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nkb extends AnimatorListenerAdapter {
    public final byte a;
    public final dkb b;

    public nkb(dkb dkbVar, byte b) {
        this.a = b;
        this.b = dkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ukb ukbVar = dkbVar.b;
                fm9 fm9Var = ukbVar.u1;
                if (fm9Var != null) {
                    fm9Var.b();
                    ukbVar.w.removeView(ukbVar.u1);
                }
                ukbVar.u1 = null;
                ukbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                fm9 fm9Var2 = dkbVar.b.u1;
                if (fm9Var2 != null) {
                    fm9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
