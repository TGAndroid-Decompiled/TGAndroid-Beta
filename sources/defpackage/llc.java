package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class llc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xlc b;

    public llc(xlc xlcVar, byte b) {
        this.a = b;
        this.b = xlcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xlc xlcVar = this.b;
        switch (b) {
            case 0:
                xlcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = xlcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (xlcVar.E) {
                        xlcVar.G(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        xlcVar.G(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        xlcVar.G(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        xlcVar.G(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    xlcVar.c = floatValue;
                    xlcVar.y(true);
                    nlc nlcVar = xlcVar.N;
                    if (nlcVar != null) {
                        nlcVar.w.invalidate();
                        xlcVar.N.w.j1();
                        xlcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xlcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                xlcVar.O.onAnimationUpdate(valueAnimator);
                xlcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xlcVar.N.w.j1();
                xlcVar.N.invalidate();
                return;
            default:
                xlcVar.getClass();
                xlcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
