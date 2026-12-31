package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class r3a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q5a b;

    public r3a(q5a q5aVar, byte b) {
        this.a = b;
        this.b = q5aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                q5aVar.getClass();
                q5aVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                k4a k4aVar = q5aVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5aVar.setTranslationY((1.0f - floatValue) * pm.M(8.0f));
                View view = q5aVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                b72 b72Var = q5aVar.r0;
                if (b72Var != null) {
                    b72Var.setAlpha(floatValue * floatValue);
                }
                k4aVar.setAlpha(floatValue);
                k4aVar.invalidate();
                q5aVar.invalidate();
                return;
            case 2:
                q5aVar.k();
                return;
            default:
                View view2 = q5aVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = ave.s(ave.u0(ave.A8, q5aVar.d1), en2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = q5aVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                b72 b72Var2 = q5aVar.r0;
                if (b72Var2 != null) {
                    b72Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
