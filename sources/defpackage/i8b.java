package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i8b extends AnimatorListenerAdapter {
    public final byte a;
    public final j8b b;

    public i8b(j8b j8bVar, byte b) {
        this.a = b;
        this.b = j8bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j8b j8bVar = this.b;
        switch (b) {
            case 0:
                j8bVar.E = 1.0f;
                j8bVar.invalidate();
                j8bVar.H = null;
                return;
            case 1:
                j8bVar.m(((Float) j8bVar.w.getAnimatedValue()).floatValue());
                j8bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                j8bVar.G = null;
                return;
        }
    }
}
