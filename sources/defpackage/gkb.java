package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gkb extends AnimatorListenerAdapter {
    public final byte a;
    public final hkb b;

    public gkb(hkb hkbVar, byte b) {
        this.a = b;
        this.b = hkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hkb hkbVar = this.b;
        switch (b) {
            case 0:
                hkbVar.H = 1.0f;
                hkbVar.invalidate();
                hkbVar.K = null;
                return;
            case 1:
                hkbVar.m(((Float) hkbVar.w.getAnimatedValue()).floatValue());
                hkbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                hkbVar.J = null;
                return;
        }
    }
}
