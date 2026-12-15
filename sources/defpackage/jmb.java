package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jmb extends AnimatorListenerAdapter {
    public final byte a;
    public final zlb b;

    public jmb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qmb qmbVar = zlbVar.b;
                nn9 nn9Var = qmbVar.u1;
                if (nn9Var != null) {
                    nn9Var.b();
                    qmbVar.w.removeView(qmbVar.u1);
                }
                qmbVar.u1 = null;
                qmbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                nn9 nn9Var2 = zlbVar.b.u1;
                if (nn9Var2 != null) {
                    nn9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
