package defpackage;

import android.animation.ValueAnimator;
public final class clb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zlb b;

    public clb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.d1.m();
                return;
            default:
                zlbVar.n0();
                return;
        }
    }
}
