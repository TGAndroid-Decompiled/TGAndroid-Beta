package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vab extends AnimatorListenerAdapter {
    public final byte a;
    public final wab b;

    public vab(wab wabVar, byte b) {
        this.a = b;
        this.b = wabVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wab wabVar = this.b;
        switch (b) {
            case 0:
                wabVar.E = 1.0f;
                wabVar.invalidate();
                wabVar.H = null;
                return;
            case 1:
                wabVar.m(((Float) wabVar.w.getAnimatedValue()).floatValue());
                wabVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                wabVar.G = null;
                return;
        }
    }
}
