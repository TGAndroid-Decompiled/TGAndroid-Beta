package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h0c extends AnimatorListenerAdapter {
    public final a1c a;

    public h0c(a1c a1cVar) {
        this.a = a1cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a1c a1cVar = this.a;
        if (a1cVar.Y0 == null) {
            a1cVar.L0[0].setVisibility(4);
        }
    }
}
