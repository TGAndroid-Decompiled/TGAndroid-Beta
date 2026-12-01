package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class avb extends AnimatorListenerAdapter {
    public final uvb a;

    public avb(uvb uvbVar) {
        this.a = uvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        uvb uvbVar = this.a;
        w0d[] w0dVarArr = uvbVar.L0;
        if (uvbVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        w0dVarArr[c].setVisibility(4);
    }
}
