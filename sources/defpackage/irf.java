package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class irf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final urf b;

    public irf(urf urfVar, byte b) {
        this.a = b;
        this.b = urfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        urf urfVar = this.b;
        switch (b) {
            case 0:
                urfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = urfVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (urfVar.H) {
                        urfVar.D(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        urfVar.D(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        urfVar.D(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        urfVar.D(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    urfVar.c = floatValue;
                    urfVar.v(true);
                    krf krfVar = urfVar.Q;
                    if (krfVar != null) {
                        krfVar.w.invalidate();
                        urfVar.Q.w.n1();
                        urfVar.Q.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                urfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                urfVar.R.onAnimationUpdate(valueAnimator);
                urfVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urfVar.Q.w.n1();
                urfVar.Q.invalidate();
                return;
            default:
                urfVar.getClass();
                urfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
