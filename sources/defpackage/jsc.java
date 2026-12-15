package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class jsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vsc b;

    public jsc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                vscVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = vscVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (vscVar.E) {
                        vscVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        vscVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        vscVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        vscVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    vscVar.c = floatValue;
                    vscVar.x(true);
                    lsc lscVar = vscVar.N;
                    if (lscVar != null) {
                        lscVar.w.invalidate();
                        vscVar.N.w.m1();
                        vscVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vscVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                vscVar.O.onAnimationUpdate(valueAnimator);
                vscVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vscVar.N.w.m1();
                vscVar.N.invalidate();
                return;
            default:
                vscVar.getClass();
                vscVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
