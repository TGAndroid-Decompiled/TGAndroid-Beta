package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c0c extends AnimatorListenerAdapter {
    public final w0c a;

    public c0c(w0c w0cVar) {
        this.a = w0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        w0c w0cVar = this.a;
        c6d[] c6dVarArr = w0cVar.L0;
        if (w0cVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        c6dVarArr[c].setVisibility(4);
    }
}
