package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class g7a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e9a b;

    public g7a(e9a e9aVar, byte b) {
        this.a = b;
        this.b = e9aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e9a e9aVar = this.b;
        switch (b) {
            case 0:
                e9aVar.getClass();
                e9aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                y7a y7aVar = e9aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e9aVar.setTranslationY((1.0f - floatValue) * am.M(8.0f));
                View view = e9aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                n82 n82Var = e9aVar.o0;
                if (n82Var != null) {
                    n82Var.setAlpha(floatValue * floatValue);
                }
                y7aVar.setAlpha(floatValue);
                y7aVar.invalidate();
                e9aVar.invalidate();
                return;
            case 2:
                e9aVar.l();
                return;
            default:
                View view2 = e9aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = jwb.v(jwb.w0(jwb.G8, e9aVar.a1), vo2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = e9aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                n82 n82Var2 = e9aVar.o0;
                if (n82Var2 != null) {
                    n82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
