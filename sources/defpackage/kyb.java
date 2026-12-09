package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kyb extends AnimatorListenerAdapter {
    public final dzb a;

    public kyb(dzb dzbVar) {
        this.a = dzbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        dzb dzbVar = this.a;
        if (dzbVar.Y0 == null) {
            dzbVar.L0[0].setVisibility(4);
        }
    }
}
