package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class toe implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fpe b;

    public toe(fpe fpeVar, byte b) {
        this.a = b;
        this.b = fpeVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fpe fpeVar = this.b;
        switch (b) {
            case 0:
                fpeVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = fpeVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (fpeVar.H) {
                        fpeVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        fpeVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        fpeVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        fpeVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    fpeVar.c = floatValue;
                    fpeVar.w(true);
                    voe voeVar = fpeVar.Q;
                    if (voeVar != null) {
                        voeVar.w.invalidate();
                        fpeVar.Q.w.n1();
                        fpeVar.Q.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fpeVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                fpeVar.R.onAnimationUpdate(valueAnimator);
                fpeVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpeVar.Q.w.n1();
                fpeVar.Q.invalidate();
                return;
            default:
                fpeVar.getClass();
                fpeVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
