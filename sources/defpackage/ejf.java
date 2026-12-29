package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ejf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qjf b;

    public ejf(qjf qjfVar, byte b) {
        this.a = b;
        this.b = qjfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                qjfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = qjfVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (qjfVar.H) {
                        qjfVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        qjfVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        qjfVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        qjfVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    qjfVar.c = floatValue;
                    qjfVar.x(true);
                    gjf gjfVar = qjfVar.Q;
                    if (gjfVar != null) {
                        gjfVar.w.invalidate();
                        qjfVar.Q.w.n1();
                        qjfVar.Q.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                qjfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                qjfVar.R.onAnimationUpdate(valueAnimator);
                qjfVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qjfVar.Q.w.n1();
                qjfVar.Q.invalidate();
                return;
            default:
                qjfVar.getClass();
                qjfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
