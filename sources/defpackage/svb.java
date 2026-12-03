package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class svb extends AnimatorListenerAdapter {
    public final mwb a;

    public svb(mwb mwbVar) {
        this.a = mwbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        mwb mwbVar = this.a;
        r1d[] r1dVarArr = mwbVar.L0;
        if (mwbVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        r1dVarArr[c].setVisibility(4);
    }
}
