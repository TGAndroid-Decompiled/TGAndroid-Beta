package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class a5a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y6a b;

    public a5a(y6a y6aVar, byte b) {
        this.a = b;
        this.b = y6aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y6a y6aVar = this.b;
        switch (b) {
            case 0:
                y6aVar.getClass();
                y6aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                s5a s5aVar = y6aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y6aVar.setTranslationY((1.0f - floatValue) * pl.M(8.0f));
                View view = y6aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                i82 i82Var = y6aVar.o0;
                if (i82Var != null) {
                    i82Var.setAlpha(floatValue * floatValue);
                }
                s5aVar.setAlpha(floatValue);
                s5aVar.invalidate();
                y6aVar.invalidate();
                return;
            case 2:
                y6aVar.l();
                return;
            default:
                View view2 = y6aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = wtb.v(wtb.v0(wtb.G8, y6aVar.a1), mo2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = y6aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                i82 i82Var2 = y6aVar.o0;
                if (i82Var2 != null) {
                    i82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
