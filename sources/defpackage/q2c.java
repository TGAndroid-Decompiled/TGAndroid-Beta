package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q2c extends AnimatorListenerAdapter {
    public final k3c a;

    public q2c(k3c k3cVar) {
        this.a = k3cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        k3c k3cVar = this.a;
        n9d[] n9dVarArr = k3cVar.L0;
        if (k3cVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        n9dVarArr[c].setVisibility(4);
    }
}
