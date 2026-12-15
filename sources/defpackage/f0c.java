package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f0c extends AnimatorListenerAdapter {
    public final y0c a;

    public f0c(y0c y0cVar) {
        this.a = y0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        y0c y0cVar = this.a;
        if (y0cVar.Y0 == null) {
            y0cVar.L0[0].setVisibility(4);
        }
    }
}
