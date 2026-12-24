package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class uub extends AnimatorListenerAdapter {
    public final byte a;
    public final svb b;

    public uub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.n2 = null;
                svbVar.r.setTranslationY(0.0f);
                svbVar.r.b(0.0f);
                return;
            case 1:
                svbVar.n.removeView(svbVar.Q0);
                svbVar.Q0 = null;
                svbVar.r2 = null;
                svbVar.t2 = null;
                sa6 sa6Var = svbVar.g1.P;
                boolean z = true;
                if (svbVar.j0 == 1) {
                    z = false;
                }
                sa6Var.b(z);
                return;
            default:
                dvb dvbVar = svbVar.H2;
                if (dvbVar != null) {
                    if (dvbVar.getParent() != null) {
                        ((ViewGroup) svbVar.H2.getParent()).removeView(svbVar.H2);
                    }
                    svbVar.H2 = null;
                }
                svbVar.J2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
