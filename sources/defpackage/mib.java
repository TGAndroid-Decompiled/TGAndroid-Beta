package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class mib extends AnimatorListenerAdapter {
    public final byte a;
    public final kjb b;

    public mib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.k2 = null;
                kjbVar.r.setTranslationY(0.0f);
                kjbVar.r.b(0.0f);
                return;
            case 1:
                kjbVar.n.removeView(kjbVar.N0);
                kjbVar.N0 = null;
                kjbVar.o2 = null;
                kjbVar.q2 = null;
                c26 c26Var = kjbVar.d1.M;
                boolean z = true;
                if (kjbVar.g0 == 1) {
                    z = false;
                }
                c26Var.b(z);
                return;
            default:
                uib uibVar = kjbVar.E2;
                if (uibVar != null) {
                    if (uibVar.getParent() != null) {
                        ((ViewGroup) kjbVar.E2.getParent()).removeView(kjbVar.E2);
                    }
                    kjbVar.E2 = null;
                }
                kjbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
