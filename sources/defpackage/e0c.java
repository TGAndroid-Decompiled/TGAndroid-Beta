package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e0c extends AnimatorListenerAdapter {
    public final y0c a;

    public e0c(y0c y0cVar) {
        this.a = y0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        y0c y0cVar = this.a;
        e6d[] e6dVarArr = y0cVar.L0;
        if (y0cVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        e6dVarArr[c].setVisibility(4);
    }
}
