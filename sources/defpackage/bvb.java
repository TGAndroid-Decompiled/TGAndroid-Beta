package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bvb extends AnimatorListenerAdapter {
    public final uvb a;

    public bvb(uvb uvbVar) {
        this.a = uvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        uvb uvbVar = this.a;
        if (uvbVar.Y0 == null) {
            uvbVar.L0[0].setVisibility(4);
        }
    }
}
