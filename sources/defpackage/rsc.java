package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class rsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dtc b;

    public rsc(dtc dtcVar, byte b) {
        this.a = b;
        this.b = dtcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dtc dtcVar = this.b;
        switch (b) {
            case 0:
                dtcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = dtcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (dtcVar.E) {
                        dtcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        dtcVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        dtcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        dtcVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    dtcVar.c = floatValue;
                    dtcVar.x(true);
                    tsc tscVar = dtcVar.N;
                    if (tscVar != null) {
                        tscVar.w.invalidate();
                        dtcVar.N.w.m1();
                        dtcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dtcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                dtcVar.O.onAnimationUpdate(valueAnimator);
                dtcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dtcVar.N.w.m1();
                dtcVar.N.invalidate();
                return;
            default:
                dtcVar.getClass();
                dtcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
