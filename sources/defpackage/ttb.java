package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ttb extends AnimatorListenerAdapter {
    public final nub a;

    public ttb(nub nubVar) {
        this.a = nubVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        nub nubVar = this.a;
        szc[] szcVarArr = nubVar.L0;
        if (nubVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        szcVarArr[c].setVisibility(4);
    }
}
