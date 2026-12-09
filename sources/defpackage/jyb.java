package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jyb extends AnimatorListenerAdapter {
    public final dzb a;

    public jyb(dzb dzbVar) {
        this.a = dzbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        dzb dzbVar = this.a;
        j4d[] j4dVarArr = dzbVar.L0;
        if (dzbVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        j4dVarArr[c].setVisibility(4);
    }
}
