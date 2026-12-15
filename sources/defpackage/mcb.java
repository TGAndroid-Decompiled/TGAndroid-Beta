package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mcb extends AnimatorListenerAdapter {
    public final byte a;
    public final ncb b;

    public mcb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                ncbVar.E = 1.0f;
                ncbVar.invalidate();
                ncbVar.H = null;
                return;
            case 1:
                ncbVar.m(((Float) ncbVar.w.getAnimatedValue()).floatValue());
                ncbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                ncbVar.G = null;
                return;
        }
    }
}
