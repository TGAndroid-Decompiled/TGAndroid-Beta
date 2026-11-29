package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k5b extends AnimatorListenerAdapter {
    public final byte a;
    public final l5b b;

    public k5b(l5b l5bVar, byte b) {
        this.a = b;
        this.b = l5bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l5b l5bVar = this.b;
        switch (b) {
            case 0:
                l5bVar.E = 1.0f;
                l5bVar.invalidate();
                l5bVar.H = null;
                return;
            case 1:
                l5bVar.m(((Float) l5bVar.w.getAnimatedValue()).floatValue());
                l5bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                l5bVar.G = null;
                return;
        }
    }
}
