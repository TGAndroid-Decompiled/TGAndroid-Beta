package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class job extends AnimatorListenerAdapter {
    public final byte a;
    public final znb b;

    public job(znb znbVar, byte b) {
        this.a = b;
        this.b = znbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        znb znbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qob qobVar = znbVar.b;
                lp9 lp9Var = qobVar.u1;
                if (lp9Var != null) {
                    lp9Var.b();
                    qobVar.w.removeView(qobVar.u1);
                }
                qobVar.u1 = null;
                qobVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                lp9 lp9Var2 = znbVar.b.u1;
                if (lp9Var2 != null) {
                    lp9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
