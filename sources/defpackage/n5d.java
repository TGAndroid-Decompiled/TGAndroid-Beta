package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class n5d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z5d b;

    public n5d(z5d z5dVar, byte b) {
        this.a = b;
        this.b = z5dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z5d z5dVar = this.b;
        switch (b) {
            case 0:
                z5dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = z5dVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (z5dVar.H) {
                        z5dVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        z5dVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        z5dVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        z5dVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    z5dVar.c = floatValue;
                    z5dVar.x(true);
                    p5d p5dVar = z5dVar.Q;
                    if (p5dVar != null) {
                        p5dVar.w.invalidate();
                        z5dVar.Q.w.n1();
                        z5dVar.Q.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                z5dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                z5dVar.R.onAnimationUpdate(valueAnimator);
                z5dVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z5dVar.Q.w.n1();
                z5dVar.Q.invalidate();
                return;
            default:
                z5dVar.getClass();
                z5dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
