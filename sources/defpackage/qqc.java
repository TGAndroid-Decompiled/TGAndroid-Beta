package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class qqc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final crc b;

    public qqc(crc crcVar, byte b) {
        this.a = b;
        this.b = crcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        crc crcVar = this.b;
        switch (b) {
            case 0:
                crcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = crcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (crcVar.E) {
                        crcVar.D(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        crcVar.D(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        crcVar.D(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        crcVar.D(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    crcVar.c = floatValue;
                    crcVar.v(true);
                    sqc sqcVar = crcVar.N;
                    if (sqcVar != null) {
                        sqcVar.w.invalidate();
                        crcVar.N.w.m1();
                        crcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                crcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                crcVar.O.onAnimationUpdate(valueAnimator);
                crcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                crcVar.N.w.m1();
                crcVar.N.invalidate();
                return;
            default:
                crcVar.getClass();
                crcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
