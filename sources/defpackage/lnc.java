package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class lnc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xnc b;

    public lnc(xnc xncVar, byte b) {
        this.a = b;
        this.b = xncVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xnc xncVar = this.b;
        switch (b) {
            case 0:
                xncVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = xncVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (xncVar.E) {
                        xncVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        xncVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        xncVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        xncVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    xncVar.c = floatValue;
                    xncVar.x(true);
                    nnc nncVar = xncVar.N;
                    if (nncVar != null) {
                        nncVar.w.invalidate();
                        xncVar.N.w.l1();
                        xncVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xncVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                xncVar.O.onAnimationUpdate(valueAnimator);
                xncVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xncVar.N.w.l1();
                xncVar.N.invalidate();
                return;
            default:
                xncVar.getClass();
                xncVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
