package defpackage;

import android.animation.ValueAnimator;
public final class jvf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kvf b;

    public jvf(kvf kvfVar, byte b) {
        this.a = b;
        this.b = kvfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kvf kvfVar = this.b;
        switch (b) {
            case 0:
                kvfVar.getClass();
                kvfVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kvfVar.a(kvfVar.V, kvfVar.W);
                return;
            default:
                kvfVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kvfVar.invalidate();
                return;
        }
    }
}
