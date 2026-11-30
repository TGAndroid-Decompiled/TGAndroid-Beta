package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class seb extends AnimatorListenerAdapter {
    public final byte a;
    public final qfb b;

    public seb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.k2 = null;
                qfbVar.r.setTranslationY(0.0f);
                qfbVar.r.b(0.0f);
                return;
            case 1:
                qfbVar.n.removeView(qfbVar.N0);
                qfbVar.N0 = null;
                qfbVar.o2 = null;
                qfbVar.q2 = null;
                vz5 vz5Var = qfbVar.d1.M;
                boolean z = true;
                if (qfbVar.g0 == 1) {
                    z = false;
                }
                vz5Var.b(z);
                return;
            default:
                afb afbVar = qfbVar.E2;
                if (afbVar != null) {
                    if (afbVar.getParent() != null) {
                        ((ViewGroup) qfbVar.E2.getParent()).removeView(qfbVar.E2);
                    }
                    qfbVar.E2 = null;
                }
                qfbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
