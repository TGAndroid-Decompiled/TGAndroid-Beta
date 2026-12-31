package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h5b extends AnimatorListenerAdapter {
    public final byte a;
    public final i5b b;

    public h5b(i5b i5bVar, byte b) {
        this.a = b;
        this.b = i5bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i5b i5bVar = this.b;
        switch (b) {
            case 0:
                i5bVar.H = 1.0f;
                i5bVar.invalidate();
                i5bVar.K = null;
                return;
            case 1:
                i5bVar.m(((Float) i5bVar.w.getAnimatedValue()).floatValue());
                i5bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                i5bVar.J = null;
                return;
        }
    }
}
