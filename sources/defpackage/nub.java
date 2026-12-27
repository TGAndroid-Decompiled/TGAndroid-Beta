package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class nub extends AnimatorListenerAdapter {
    public final byte a;
    public final lvb b;

    public nub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.n2 = null;
                lvbVar.r.setTranslationY(0.0f);
                lvbVar.r.b(0.0f);
                return;
            case 1:
                lvbVar.n.removeView(lvbVar.Q0);
                lvbVar.Q0 = null;
                lvbVar.r2 = null;
                lvbVar.t2 = null;
                ka6 ka6Var = lvbVar.g1.P;
                boolean z = true;
                if (lvbVar.j0 == 1) {
                    z = false;
                }
                ka6Var.b(z);
                return;
            default:
                wub wubVar = lvbVar.H2;
                if (wubVar != null) {
                    if (wubVar.getParent() != null) {
                        ((ViewGroup) lvbVar.H2.getParent()).removeView(lvbVar.H2);
                    }
                    lvbVar.H2 = null;
                }
                lvbVar.J2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
