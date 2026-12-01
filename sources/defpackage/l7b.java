package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l7b extends AnimatorListenerAdapter {
    public final byte a;
    public final m7b b;

    public l7b(m7b m7bVar, byte b) {
        this.a = b;
        this.b = m7bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m7b m7bVar = this.b;
        switch (b) {
            case 0:
                m7bVar.E = 1.0f;
                m7bVar.invalidate();
                m7bVar.H = null;
                return;
            case 1:
                m7bVar.m(((Float) m7bVar.w.getAnimatedValue()).floatValue());
                m7bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                m7bVar.G = null;
                return;
        }
    }
}
