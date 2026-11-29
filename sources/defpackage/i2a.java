package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class i2a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g4a b;

    public i2a(g4a g4aVar, byte b) {
        this.a = b;
        this.b = g4aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g4a g4aVar = this.b;
        switch (b) {
            case 0:
                g4aVar.getClass();
                g4aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                a3a a3aVar = g4aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g4aVar.setTranslationY((1.0f - floatValue) * hm.L(8.0f));
                View view = g4aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                w72 w72Var = g4aVar.o0;
                if (w72Var != null) {
                    w72Var.setAlpha(floatValue * floatValue);
                }
                a3aVar.setAlpha(floatValue);
                a3aVar.invalidate();
                g4aVar.invalidate();
                return;
            case 2:
                g4aVar.l();
                return;
            default:
                View view2 = g4aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = brb.v(brb.v0(brb.G8, g4aVar.a1), co2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = g4aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                w72 w72Var2 = g4aVar.o0;
                if (w72Var2 != null) {
                    w72Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
