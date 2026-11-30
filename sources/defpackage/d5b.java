package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d5b extends AnimatorListenerAdapter {
    public final byte a;
    public final e5b b;

    public d5b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.E = 1.0f;
                e5bVar.invalidate();
                e5bVar.H = null;
                return;
            case 1:
                e5bVar.m(((Float) e5bVar.w.getAnimatedValue()).floatValue());
                e5bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                e5bVar.G = null;
                return;
        }
    }
}
