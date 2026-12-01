package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class pnc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boc b;

    public pnc(boc bocVar, byte b) {
        this.a = b;
        this.b = bocVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boc bocVar = this.b;
        switch (b) {
            case 0:
                bocVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = bocVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (bocVar.E) {
                        bocVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        bocVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        bocVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        bocVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    bocVar.c = floatValue;
                    bocVar.x(true);
                    rnc rncVar = bocVar.N;
                    if (rncVar != null) {
                        rncVar.w.invalidate();
                        bocVar.N.w.l1();
                        bocVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                bocVar.O.onAnimationUpdate(valueAnimator);
                bocVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bocVar.N.w.l1();
                bocVar.N.invalidate();
                return;
            default:
                bocVar.getClass();
                bocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
