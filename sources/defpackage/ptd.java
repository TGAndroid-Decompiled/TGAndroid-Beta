package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ptd extends AnimatorListenerAdapter {
    public final jud a;

    public ptd(jud judVar) {
        this.a = judVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        jud judVar = this.a;
        k2f[] k2fVarArr = judVar.O0;
        if (judVar.b1 != null) {
            c = 0;
        } else {
            c = 2;
        }
        k2fVarArr[c].setVisibility(4);
    }
}
