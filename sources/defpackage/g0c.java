package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g0c extends AnimatorListenerAdapter {
    public final a1c a;

    public g0c(a1c a1cVar) {
        this.a = a1cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        a1c a1cVar = this.a;
        g6d[] g6dVarArr = a1cVar.L0;
        if (a1cVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        g6dVarArr[c].setVisibility(4);
    }
}
