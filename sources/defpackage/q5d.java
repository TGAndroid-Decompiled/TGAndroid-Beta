package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class q5d extends AnimatorListenerAdapter {
    public boolean a;
    public final View b;
    public final float c;
    public final z5d d;

    public q5d(z5d z5dVar, View view, float f) {
        this.d = z5dVar;
        this.b = view;
        this.c = f;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        this.a = true;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        if (!this.a) {
            this.d.F(this.b, this.c);
        }
    }
}
