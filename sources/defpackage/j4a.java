package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class j4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h6a b;

    public j4a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                h6aVar.getClass();
                h6aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                b5a b5aVar = h6aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.setTranslationY((1.0f - floatValue) * gl.M(8.0f));
                View view = h6aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                u72 u72Var = h6aVar.o0;
                if (u72Var != null) {
                    u72Var.setAlpha(floatValue * floatValue);
                }
                b5aVar.setAlpha(floatValue);
                b5aVar.invalidate();
                h6aVar.invalidate();
                return;
            case 2:
                h6aVar.l();
                return;
            default:
                View view2 = h6aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = ctb.v(ctb.v0(ctb.G8, h6aVar.a1), yn2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = h6aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                u72 u72Var2 = h6aVar.o0;
                if (u72Var2 != null) {
                    u72Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
