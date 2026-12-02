package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class koc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final woc b;

    public koc(woc wocVar, byte b) {
        this.a = b;
        this.b = wocVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        woc wocVar = this.b;
        switch (b) {
            case 0:
                wocVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = wocVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (wocVar.E) {
                        wocVar.E(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        wocVar.E(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        wocVar.E(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        wocVar.E(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    wocVar.c = floatValue;
                    wocVar.w(true);
                    moc mocVar = wocVar.N;
                    if (mocVar != null) {
                        mocVar.w.invalidate();
                        wocVar.N.w.m1();
                        wocVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                wocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                wocVar.O.onAnimationUpdate(valueAnimator);
                wocVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wocVar.N.w.m1();
                wocVar.N.invalidate();
                return;
            default:
                wocVar.getClass();
                wocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
