package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eab extends AnimatorListenerAdapter {
    public final byte a;
    public final fab b;

    public eab(fab fabVar, byte b) {
        this.a = b;
        this.b = fabVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fab fabVar = this.b;
        switch (b) {
            case 0:
                fabVar.E = 1.0f;
                fabVar.invalidate();
                fabVar.H = null;
                return;
            case 1:
                fabVar.m(((Float) fabVar.w.getAnimatedValue()).floatValue());
                fabVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                fabVar.G = null;
                return;
        }
    }
}
