package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class cwc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final owc b;

    public cwc(owc owcVar, byte b) {
        this.a = b;
        this.b = owcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        owc owcVar = this.b;
        switch (b) {
            case 0:
                owcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = owcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (owcVar.E) {
                        owcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        owcVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        owcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        owcVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    owcVar.c = floatValue;
                    owcVar.x(true);
                    ewc ewcVar = owcVar.N;
                    if (ewcVar != null) {
                        ewcVar.w.invalidate();
                        owcVar.N.w.n1();
                        owcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                owcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                owcVar.O.onAnimationUpdate(valueAnimator);
                owcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                owcVar.N.w.n1();
                owcVar.N.invalidate();
                return;
            default:
                owcVar.getClass();
                owcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
