package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class gqc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tqc b;

    public gqc(tqc tqcVar, byte b) {
        this.a = b;
        this.b = tqcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tqc tqcVar = this.b;
        switch (b) {
            case 0:
                tqcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = tqcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (tqcVar.E) {
                        tqcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        tqcVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        tqcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        tqcVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    tqcVar.c = floatValue;
                    tqcVar.x(true);
                    iqc iqcVar = tqcVar.N;
                    if (iqcVar != null) {
                        iqcVar.w.invalidate();
                        tqcVar.N.w.m1();
                        tqcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                tqcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                tqcVar.O.onAnimationUpdate(valueAnimator);
                tqcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tqcVar.N.w.m1();
                tqcVar.N.invalidate();
                return;
            default:
                tqcVar.getClass();
                tqcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
