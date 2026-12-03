package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class joc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final voc b;

    public joc(voc vocVar, byte b) {
        this.a = b;
        this.b = vocVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        voc vocVar = this.b;
        switch (b) {
            case 0:
                vocVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = vocVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (vocVar.E) {
                        vocVar.E(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        vocVar.E(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        vocVar.E(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        vocVar.E(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    vocVar.c = floatValue;
                    vocVar.w(true);
                    loc locVar = vocVar.N;
                    if (locVar != null) {
                        locVar.w.invalidate();
                        vocVar.N.w.m1();
                        vocVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                vocVar.O.onAnimationUpdate(valueAnimator);
                vocVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vocVar.N.w.m1();
                vocVar.N.invalidate();
                return;
            default:
                vocVar.getClass();
                vocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
