package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qxb extends AnimatorListenerAdapter {
    public final jyb a;

    public qxb(jyb jybVar) {
        this.a = jybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jyb jybVar = this.a;
        if (jybVar.Y0 == null) {
            jybVar.L0[0].setVisibility(4);
        }
    }
}
