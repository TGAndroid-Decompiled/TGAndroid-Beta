package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class blb extends AnimatorListenerAdapter {
    public final byte a;
    public final zlb b;

    public blb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.k2 = null;
                zlbVar.r.setTranslationY(0.0f);
                zlbVar.r.b(0.0f);
                return;
            case 1:
                zlbVar.n.removeView(zlbVar.N0);
                zlbVar.N0 = null;
                zlbVar.o2 = null;
                zlbVar.q2 = null;
                g46 g46Var = zlbVar.d1.M;
                boolean z = true;
                if (zlbVar.g0 == 1) {
                    z = false;
                }
                g46Var.b(z);
                return;
            default:
                jlb jlbVar = zlbVar.E2;
                if (jlbVar != null) {
                    if (jlbVar.getParent() != null) {
                        ((ViewGroup) zlbVar.E2.getParent()).removeView(zlbVar.E2);
                    }
                    zlbVar.E2 = null;
                }
                zlbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
