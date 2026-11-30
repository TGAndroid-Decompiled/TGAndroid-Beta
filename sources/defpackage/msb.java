package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class msb extends AnimatorListenerAdapter {
    public final ftb a;

    public msb(ftb ftbVar) {
        this.a = ftbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ftb ftbVar = this.a;
        if (ftbVar.Y0 == null) {
            ftbVar.L0[0].setVisibility(4);
        }
    }
}
