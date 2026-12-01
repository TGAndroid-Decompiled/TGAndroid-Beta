package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class inc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final unc b;

    public inc(unc uncVar, byte b) {
        this.a = b;
        this.b = uncVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        unc uncVar = this.b;
        switch (b) {
            case 0:
                uncVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = uncVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (uncVar.E) {
                        uncVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        uncVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        uncVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        uncVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    uncVar.c = floatValue;
                    uncVar.x(true);
                    knc kncVar = uncVar.N;
                    if (kncVar != null) {
                        kncVar.w.invalidate();
                        uncVar.N.w.l1();
                        uncVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                uncVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                uncVar.O.onAnimationUpdate(valueAnimator);
                uncVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uncVar.N.w.l1();
                uncVar.N.invalidate();
                return;
            default:
                uncVar.getClass();
                uncVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
