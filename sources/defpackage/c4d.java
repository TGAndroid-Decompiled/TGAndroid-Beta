package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class c4d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o4d b;

    public c4d(o4d o4dVar, byte b) {
        this.a = b;
        this.b = o4dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o4d o4dVar = this.b;
        switch (b) {
            case 0:
                o4dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = o4dVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (o4dVar.H) {
                        o4dVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        o4dVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        o4dVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        o4dVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    o4dVar.c = floatValue;
                    o4dVar.x(true);
                    e4d e4dVar = o4dVar.Q;
                    if (e4dVar != null) {
                        e4dVar.w.invalidate();
                        o4dVar.Q.w.n1();
                        o4dVar.Q.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                o4dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                o4dVar.R.onAnimationUpdate(valueAnimator);
                o4dVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4dVar.Q.w.n1();
                o4dVar.Q.invalidate();
                return;
            default:
                o4dVar.getClass();
                o4dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
