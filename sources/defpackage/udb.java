package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class udb extends AnimatorListenerAdapter {
    public final byte a;
    public final seb b;

    public udb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.k2 = null;
                sebVar.r.setTranslationY(0.0f);
                sebVar.r.b(0.0f);
                return;
            case 1:
                sebVar.n.removeView(sebVar.N0);
                sebVar.N0 = null;
                sebVar.o2 = null;
                sebVar.q2 = null;
                nz5 nz5Var = sebVar.d1.M;
                boolean z = true;
                if (sebVar.g0 == 1) {
                    z = false;
                }
                nz5Var.b(z);
                return;
            default:
                ceb cebVar = sebVar.E2;
                if (cebVar != null) {
                    if (cebVar.getParent() != null) {
                        ((ViewGroup) sebVar.E2.getParent()).removeView(sebVar.E2);
                    }
                    sebVar.E2 = null;
                }
                sebVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
