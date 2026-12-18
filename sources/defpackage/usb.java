package defpackage;

import android.animation.ValueAnimator;
public final class usb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qtb b;

    public usb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.g1.m();
                return;
            default:
                qtbVar.n0();
                return;
        }
    }
}
