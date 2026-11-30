package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class ldb extends AnimatorListenerAdapter {
    public final byte a;
    public final jeb b;

    public ldb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.k2 = null;
                jebVar.r.setTranslationY(0.0f);
                jebVar.r.b(0.0f);
                return;
            case 1:
                jebVar.n.removeView(jebVar.N0);
                jebVar.N0 = null;
                jebVar.o2 = null;
                jebVar.q2 = null;
                sy5 sy5Var = jebVar.d1.M;
                boolean z = true;
                if (jebVar.g0 == 1) {
                    z = false;
                }
                sy5Var.b(z);
                return;
            default:
                tdb tdbVar = jebVar.D2;
                if (tdbVar != null) {
                    if (tdbVar.getParent() != null) {
                        ((ViewGroup) jebVar.D2.getParent()).removeView(jebVar.D2);
                    }
                    jebVar.D2 = null;
                }
                jebVar.F2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
