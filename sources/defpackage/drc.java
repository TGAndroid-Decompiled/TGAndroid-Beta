package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class drc extends AnimatorListenerAdapter {
    public boolean a;
    public final View b;
    public final float c;
    public final mrc d;

    public drc(mrc mrcVar, View view, float f) {
        this.d = mrcVar;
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
