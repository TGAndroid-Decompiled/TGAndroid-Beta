package defpackage;

import android.animation.ValueAnimator;
public final class dia implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gia b;

    public dia(gia giaVar, byte b) {
        this.a = b;
        this.b = giaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gia giaVar = this.b;
        switch (b) {
            case 0:
                giaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                giaVar.a0.l0.invalidate();
                return;
            case 1:
                giaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                giaVar.a0.l0.invalidate();
                return;
            default:
                giaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                giaVar.a0.l0.invalidate();
                return;
        }
    }
}
