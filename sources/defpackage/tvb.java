package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tvb extends AnimatorListenerAdapter {
    public final nwb a;

    public tvb(nwb nwbVar) {
        this.a = nwbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        nwb nwbVar = this.a;
        r1d[] r1dVarArr = nwbVar.L0;
        if (nwbVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        r1dVarArr[c].setVisibility(4);
    }
}
