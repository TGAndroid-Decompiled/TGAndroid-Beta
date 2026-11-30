package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class veb extends AnimatorListenerAdapter {
    public final byte a;
    public final leb b;

    public veb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                cfb cfbVar = lebVar.b;
                bh9 bh9Var = cfbVar.u1;
                if (bh9Var != null) {
                    bh9Var.b();
                    cfbVar.w.removeView(cfbVar.u1);
                }
                cfbVar.u1 = null;
                cfbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                bh9 bh9Var2 = lebVar.b.u1;
                if (bh9Var2 != null) {
                    bh9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
