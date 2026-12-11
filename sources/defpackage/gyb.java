package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gyb extends AnimatorListenerAdapter {
    public final zyb a;

    public gyb(zyb zybVar) {
        this.a = zybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zyb zybVar = this.a;
        if (zybVar.Y0 == null) {
            zybVar.L0[0].setVisibility(4);
        }
    }
}
