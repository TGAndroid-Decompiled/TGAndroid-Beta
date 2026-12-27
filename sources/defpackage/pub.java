package defpackage;

import android.animation.ValueAnimator;
public final class pub implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lvb b;

    public pub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.g1.m();
                return;
            default:
                lvbVar.n0();
                return;
        }
    }
}
