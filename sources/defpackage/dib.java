package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class dib extends AnimatorListenerAdapter {
    public final byte a;
    public final bjb b;

    public dib(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.k2 = null;
                bjbVar.r.setTranslationY(0.0f);
                bjbVar.r.b(0.0f);
                return;
            case 1:
                bjbVar.n.removeView(bjbVar.N0);
                bjbVar.N0 = null;
                bjbVar.o2 = null;
                bjbVar.q2 = null;
                x16 x16Var = bjbVar.d1.M;
                boolean z = true;
                if (bjbVar.g0 == 1) {
                    z = false;
                }
                x16Var.b(z);
                return;
            default:
                lib libVar = bjbVar.E2;
                if (libVar != null) {
                    if (libVar.getParent() != null) {
                        ((ViewGroup) bjbVar.E2.getParent()).removeView(bjbVar.E2);
                    }
                    bjbVar.E2 = null;
                }
                bjbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
