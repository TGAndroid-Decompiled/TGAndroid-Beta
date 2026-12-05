package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class i6a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g8a b;

    public i6a(g8a g8aVar, byte b) {
        this.a = b;
        this.b = g8aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g8a g8aVar = this.b;
        switch (b) {
            case 0:
                g8aVar.getClass();
                g8aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                a7a a7aVar = g8aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g8aVar.setTranslationY((1.0f - floatValue) * pl.M(8.0f));
                View view = g8aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                h82 h82Var = g8aVar.o0;
                if (h82Var != null) {
                    h82Var.setAlpha(floatValue * floatValue);
                }
                a7aVar.setAlpha(floatValue);
                a7aVar.invalidate();
                g8aVar.invalidate();
                return;
            case 2:
                g8aVar.l();
                return;
            default:
                View view2 = g8aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = lvb.v(lvb.v0(lvb.G8, g8aVar.a1), mo2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = g8aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                h82 h82Var2 = g8aVar.o0;
                if (h82Var2 != null) {
                    h82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
