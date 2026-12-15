package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gmb extends AnimatorListenerAdapter {
    public final byte a;
    public final wlb b;

    public gmb(wlb wlbVar, byte b) {
        this.a = b;
        this.b = wlbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wlb wlbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nmb nmbVar = wlbVar.b;
                mn9 mn9Var = nmbVar.u1;
                if (mn9Var != null) {
                    mn9Var.b();
                    nmbVar.w.removeView(nmbVar.u1);
                }
                nmbVar.u1 = null;
                nmbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                mn9 mn9Var2 = wlbVar.b.u1;
                if (mn9Var2 != null) {
                    mn9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
