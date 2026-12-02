package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uvb extends AnimatorListenerAdapter {
    public final nwb a;

    public uvb(nwb nwbVar) {
        this.a = nwbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        nwb nwbVar = this.a;
        if (nwbVar.Y0 == null) {
            nwbVar.L0[0].setVisibility(4);
        }
    }
}
