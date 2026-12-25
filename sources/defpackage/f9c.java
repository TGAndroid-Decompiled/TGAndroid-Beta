package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f9c extends AnimatorListenerAdapter {
    public final y9c a;

    public f9c(y9c y9cVar) {
        this.a = y9cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        y9c y9cVar = this.a;
        if (y9cVar.b1 == null) {
            y9cVar.O0[0].setVisibility(4);
        }
    }
}
