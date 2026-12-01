package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o7b extends AnimatorListenerAdapter {
    public final byte a;
    public final p7b b;

    public o7b(p7b p7bVar, byte b) {
        this.a = b;
        this.b = p7bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                p7bVar.E = 1.0f;
                p7bVar.invalidate();
                p7bVar.H = null;
                return;
            case 1:
                p7bVar.m(((Float) p7bVar.w.getAnimatedValue()).floatValue());
                p7bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                p7bVar.G = null;
                return;
        }
    }
}
