package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class arc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mrc b;

    public arc(mrc mrcVar, byte b) {
        this.a = b;
        this.b = mrcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mrc mrcVar = this.b;
        switch (b) {
            case 0:
                mrcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = mrcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (mrcVar.E) {
                        mrcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        mrcVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        mrcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        mrcVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    mrcVar.c = floatValue;
                    mrcVar.w(true);
                    crc crcVar = mrcVar.N;
                    if (crcVar != null) {
                        crcVar.w.invalidate();
                        mrcVar.N.w.m1();
                        mrcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mrcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                mrcVar.O.onAnimationUpdate(valueAnimator);
                mrcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mrcVar.N.w.m1();
                mrcVar.N.invalidate();
                return;
            default:
                mrcVar.getClass();
                mrcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
