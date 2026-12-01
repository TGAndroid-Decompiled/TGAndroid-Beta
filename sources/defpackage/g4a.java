package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class g4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e6a b;

    public g4a(e6a e6aVar, byte b) {
        this.a = b;
        this.b = e6aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e6a e6aVar = this.b;
        switch (b) {
            case 0:
                e6aVar.getClass();
                e6aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                y4a y4aVar = e6aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e6aVar.setTranslationY((1.0f - floatValue) * gl.M(8.0f));
                View view = e6aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                u72 u72Var = e6aVar.o0;
                if (u72Var != null) {
                    u72Var.setAlpha(floatValue * floatValue);
                }
                y4aVar.setAlpha(floatValue);
                y4aVar.invalidate();
                e6aVar.invalidate();
                return;
            case 2:
                e6aVar.l();
                return;
            default:
                View view2 = e6aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = zsb.v(zsb.v0(zsb.G8, e6aVar.a1), yn2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = e6aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                u72 u72Var2 = e6aVar.o0;
                if (u72Var2 != null) {
                    u72Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
