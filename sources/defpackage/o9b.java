package defpackage;

import android.animation.ValueAnimator;
public final class o9b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v9b b;
    public final float c;
    public final float d;

    public o9b(v9b v9bVar, float f, float f2, byte b) {
        this.a = b;
        this.b = v9bVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        v9b v9bVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.setScrollY((int) gl.S1(f2, 0.0f, floatValue));
                u9b u9bVar = v9bVar.b0;
                u9bVar.x = gl.S1(f, 0.0f, floatValue);
                u9bVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.setScrollY((int) gl.S1(f2, Math.min((v9bVar.getMeasuredHeight() - v9bVar.u0) - gl.M(64.0f), v9bVar.r0.getBottom() - v9bVar.getMeasuredHeight()), floatValue2));
                u9b u9bVar2 = v9bVar.b0;
                u9bVar2.x = gl.S1(f, 1.0f, floatValue2);
                u9bVar2.invalidate();
                return;
        }
    }
}
