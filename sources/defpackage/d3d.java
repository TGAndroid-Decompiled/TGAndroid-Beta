package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class d3d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p3d b;

    public d3d(p3d p3dVar, byte b) {
        this.a = b;
        this.b = p3dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p3d p3dVar = this.b;
        switch (b) {
            case 0:
                p3dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = p3dVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (p3dVar.H) {
                        p3dVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        p3dVar.F(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        p3dVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        p3dVar.F(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    p3dVar.c = floatValue;
                    p3dVar.x(true);
                    f3d f3dVar = p3dVar.Q;
                    if (f3dVar != null) {
                        f3dVar.w.invalidate();
                        p3dVar.Q.w.m1();
                        p3dVar.Q.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                p3dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                p3dVar.R.onAnimationUpdate(valueAnimator);
                p3dVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3dVar.Q.w.m1();
                p3dVar.Q.invalidate();
                return;
            default:
                p3dVar.getClass();
                p3dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
