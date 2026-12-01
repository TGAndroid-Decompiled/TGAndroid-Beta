package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class k4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i6a b;

    public k4a(i6a i6aVar, byte b) {
        this.a = b;
        this.b = i6aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i6a i6aVar = this.b;
        switch (b) {
            case 0:
                i6aVar.getClass();
                i6aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                c5a c5aVar = i6aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i6aVar.setTranslationY((1.0f - floatValue) * gl.M(8.0f));
                View view = i6aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                u72 u72Var = i6aVar.o0;
                if (u72Var != null) {
                    u72Var.setAlpha(floatValue * floatValue);
                }
                c5aVar.setAlpha(floatValue);
                c5aVar.invalidate();
                i6aVar.invalidate();
                return;
            case 2:
                i6aVar.l();
                return;
            default:
                View view2 = i6aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = etb.v(etb.v0(etb.G8, i6aVar.a1), yn2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = i6aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                u72 u72Var2 = i6aVar.o0;
                if (u72Var2 != null) {
                    u72Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
