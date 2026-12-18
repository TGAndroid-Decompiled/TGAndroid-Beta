package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m8c extends AnimatorListenerAdapter {
    public final f9c a;

    public m8c(f9c f9cVar) {
        this.a = f9cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        f9c f9cVar = this.a;
        if (f9cVar.b1 == null) {
            f9cVar.O0[0].setVisibility(4);
        }
    }
}
