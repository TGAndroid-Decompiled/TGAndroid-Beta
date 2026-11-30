package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class imc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final umc b;

    public imc(umc umcVar, byte b) {
        this.a = b;
        this.b = umcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        umc umcVar = this.b;
        switch (b) {
            case 0:
                umcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = umcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (umcVar.E) {
                        umcVar.G(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        umcVar.G(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        umcVar.G(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        umcVar.G(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    umcVar.c = floatValue;
                    umcVar.y(true);
                    kmc kmcVar = umcVar.N;
                    if (kmcVar != null) {
                        kmcVar.w.invalidate();
                        umcVar.N.w.k1();
                        umcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                umcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                umcVar.O.onAnimationUpdate(valueAnimator);
                umcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                umcVar.N.w.k1();
                umcVar.N.invalidate();
                return;
            default:
                umcVar.getClass();
                umcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
