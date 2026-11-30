package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class utb extends AnimatorListenerAdapter {
    public final nub a;

    public utb(nub nubVar) {
        this.a = nubVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        nub nubVar = this.a;
        if (nubVar.Y0 == null) {
            nubVar.L0[0].setVisibility(4);
        }
    }
}
