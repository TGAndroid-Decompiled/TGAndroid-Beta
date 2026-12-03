package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class qgb extends AnimatorListenerAdapter {
    public final byte a;
    public final ohb b;

    public qgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.k2 = null;
                ohbVar.r.setTranslationY(0.0f);
                ohbVar.r.b(0.0f);
                return;
            case 1:
                ohbVar.n.removeView(ohbVar.N0);
                ohbVar.N0 = null;
                ohbVar.o2 = null;
                ohbVar.q2 = null;
                o16 o16Var = ohbVar.d1.M;
                boolean z = true;
                if (ohbVar.g0 == 1) {
                    z = false;
                }
                o16Var.b(z);
                return;
            default:
                ygb ygbVar = ohbVar.E2;
                if (ygbVar != null) {
                    if (ygbVar.getParent() != null) {
                        ((ViewGroup) ohbVar.E2.getParent()).removeView(ohbVar.E2);
                    }
                    ohbVar.E2 = null;
                }
                ohbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
