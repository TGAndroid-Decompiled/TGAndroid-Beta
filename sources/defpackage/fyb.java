package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fyb extends AnimatorListenerAdapter {
    public final zyb a;

    public fyb(zyb zybVar) {
        this.a = zybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        zyb zybVar = this.a;
        z3d[] z3dVarArr = zybVar.L0;
        if (zybVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        z3dVarArr[c].setVisibility(4);
    }
}
