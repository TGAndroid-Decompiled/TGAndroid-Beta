package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class ijb extends AnimatorListenerAdapter {
    public final byte a;
    public final gkb b;

    public ijb(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.k2 = null;
                gkbVar.r.setTranslationY(0.0f);
                gkbVar.r.b(0.0f);
                return;
            case 1:
                gkbVar.n.removeView(gkbVar.N0);
                gkbVar.N0 = null;
                gkbVar.o2 = null;
                gkbVar.q2 = null;
                h36 h36Var = gkbVar.d1.M;
                boolean z = true;
                if (gkbVar.g0 == 1) {
                    z = false;
                }
                h36Var.b(z);
                return;
            default:
                qjb qjbVar = gkbVar.E2;
                if (qjbVar != null) {
                    if (qjbVar.getParent() != null) {
                        ((ViewGroup) gkbVar.E2.getParent()).removeView(gkbVar.E2);
                    }
                    gkbVar.E2 = null;
                }
                gkbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
