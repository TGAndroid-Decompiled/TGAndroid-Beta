package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tvb extends AnimatorListenerAdapter {
    public final mwb a;

    public tvb(mwb mwbVar) {
        this.a = mwbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        mwb mwbVar = this.a;
        if (mwbVar.Y0 == null) {
            mwbVar.L0[0].setVisibility(4);
        }
    }
}
