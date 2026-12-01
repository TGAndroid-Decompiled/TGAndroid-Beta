package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dhb extends AnimatorListenerAdapter {
    public final byte a;
    public final tgb b;

    public dhb(tgb tgbVar, byte b) {
        this.a = b;
        this.b = tgbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tgb tgbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                khb khbVar = tgbVar.b;
                jj9 jj9Var = khbVar.u1;
                if (jj9Var != null) {
                    jj9Var.b();
                    khbVar.w.removeView(khbVar.u1);
                }
                khbVar.u1 = null;
                khbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                jj9 jj9Var2 = tgbVar.b.u1;
                if (jj9Var2 != null) {
                    jj9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
