package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class hff implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tff b;

    public hff(tff tffVar, byte b) {
        this.a = b;
        this.b = tffVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tff tffVar = this.b;
        switch (b) {
            case 0:
                tffVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = tffVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (tffVar.H) {
                        tffVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        tffVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        tffVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        tffVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    tffVar.c = floatValue;
                    tffVar.x(true);
                    jff jffVar = tffVar.Q;
                    if (jffVar != null) {
                        jffVar.w.invalidate();
                        tffVar.Q.w.n1();
                        tffVar.Q.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                tffVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                tffVar.R.onAnimationUpdate(valueAnimator);
                tffVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tffVar.Q.w.n1();
                tffVar.Q.invalidate();
                return;
            default:
                tffVar.getClass();
                tffVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
