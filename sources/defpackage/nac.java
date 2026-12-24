package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nac extends AnimatorListenerAdapter {
    public final hbc a;

    public nac(hbc hbcVar) {
        this.a = hbcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        hbc hbcVar = this.a;
        djd[] djdVarArr = hbcVar.O0;
        if (hbcVar.b1 != null) {
            c = 0;
        } else {
            c = 2;
        }
        djdVarArr[c].setVisibility(4);
    }
}
