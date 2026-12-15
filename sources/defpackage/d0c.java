package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d0c extends AnimatorListenerAdapter {
    public final w0c a;

    public d0c(w0c w0cVar) {
        this.a = w0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        w0c w0cVar = this.a;
        if (w0cVar.Y0 == null) {
            w0cVar.L0[0].setVisibility(4);
        }
    }
}
