package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qtd extends AnimatorListenerAdapter {
    public final jud a;

    public qtd(jud judVar) {
        this.a = judVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jud judVar = this.a;
        if (judVar.b1 == null) {
            judVar.O0[0].setVisibility(4);
        }
    }
}
