package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r2c extends AnimatorListenerAdapter {
    public final k3c a;

    public r2c(k3c k3cVar) {
        this.a = k3cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        k3c k3cVar = this.a;
        if (k3cVar.Y0 == null) {
            k3cVar.L0[0].setVisibility(4);
        }
    }
}
