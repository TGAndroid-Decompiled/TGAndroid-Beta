package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pxb extends AnimatorListenerAdapter {
    public final jyb a;

    public pxb(jyb jybVar) {
        this.a = jybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        jyb jybVar = this.a;
        o3d[] o3dVarArr = jybVar.L0;
        if (jybVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        o3dVarArr[c].setVisibility(4);
    }
}
