package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h8b extends AnimatorListenerAdapter {
    public final byte a;
    public final i8b b;

    public h8b(i8b i8bVar, byte b) {
        this.a = b;
        this.b = i8bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i8b i8bVar = this.b;
        switch (b) {
            case 0:
                i8bVar.E = 1.0f;
                i8bVar.invalidate();
                i8bVar.H = null;
                return;
            case 1:
                i8bVar.m(((Float) i8bVar.w.getAnimatedValue()).floatValue());
                i8bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                i8bVar.G = null;
                return;
        }
    }
}
