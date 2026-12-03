package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class moc extends AnimatorListenerAdapter {
    public boolean a;
    public final View b;
    public final float c;
    public final voc d;

    public moc(voc vocVar, View view, float f) {
        this.d = vocVar;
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
            this.d.E(this.b, this.c);
        }
    }
}
