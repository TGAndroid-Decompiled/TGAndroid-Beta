package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class tsb extends AnimatorListenerAdapter {
    public final byte a;
    public final qtb b;

    public tsb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.n2 = null;
                qtbVar.r.setTranslationY(0.0f);
                qtbVar.r.b(0.0f);
                return;
            case 1:
                qtbVar.n.removeView(qtbVar.Q0);
                qtbVar.Q0 = null;
                qtbVar.r2 = null;
                qtbVar.t2 = null;
                k96 k96Var = qtbVar.g1.P;
                boolean z = true;
                if (qtbVar.j0 == 1) {
                    z = false;
                }
                k96Var.b(z);
                return;
            default:
                btb btbVar = qtbVar.H2;
                if (btbVar != null) {
                    if (btbVar.getParent() != null) {
                        ((ViewGroup) qtbVar.H2.getParent()).removeView(qtbVar.H2);
                    }
                    qtbVar.H2 = null;
                }
                qtbVar.J2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
