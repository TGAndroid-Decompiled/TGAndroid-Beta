package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class vsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final htc b;

    public vsc(htc htcVar, byte b) {
        this.a = b;
        this.b = htcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        htc htcVar = this.b;
        switch (b) {
            case 0:
                htcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = htcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (htcVar.E) {
                        htcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        htcVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        htcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        htcVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    htcVar.c = floatValue;
                    htcVar.x(true);
                    xsc xscVar = htcVar.N;
                    if (xscVar != null) {
                        xscVar.w.invalidate();
                        htcVar.N.w.m1();
                        htcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                htcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                htcVar.O.onAnimationUpdate(valueAnimator);
                htcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                htcVar.N.w.m1();
                htcVar.N.invalidate();
                return;
            default:
                htcVar.getClass();
                htcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
