package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e9c extends AnimatorListenerAdapter {
    public final y9c a;

    public e9c(y9c y9cVar) {
        this.a = y9cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        y9c y9cVar = this.a;
        thd[] thdVarArr = y9cVar.O0;
        if (y9cVar.b1 != null) {
            c = 0;
        } else {
            c = 2;
        }
        thdVarArr[c].setVisibility(4);
    }
}
