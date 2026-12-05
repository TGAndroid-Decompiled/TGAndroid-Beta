package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ixb extends AnimatorListenerAdapter {
    public final cyb a;

    public ixb(cyb cybVar) {
        this.a = cybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        cyb cybVar = this.a;
        h3d[] h3dVarArr = cybVar.L0;
        if (cybVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        h3dVarArr[c].setVisibility(4);
    }
}
