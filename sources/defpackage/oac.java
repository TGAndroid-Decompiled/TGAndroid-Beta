package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oac extends AnimatorListenerAdapter {
    public final hbc a;

    public oac(hbc hbcVar) {
        this.a = hbcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hbc hbcVar = this.a;
        if (hbcVar.b1 == null) {
            hbcVar.O0[0].setVisibility(4);
        }
    }
}
