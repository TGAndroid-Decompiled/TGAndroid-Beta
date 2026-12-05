package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jxb extends AnimatorListenerAdapter {
    public final cyb a;

    public jxb(cyb cybVar) {
        this.a = cybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        cyb cybVar = this.a;
        if (cybVar.Y0 == null) {
            cybVar.L0[0].setVisibility(4);
        }
    }
}
