package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class m7a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m9a b;

    public m7a(m9a m9aVar, byte b) {
        this.a = b;
        this.b = m9aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m9a m9aVar = this.b;
        switch (b) {
            case 0:
                m9aVar.getClass();
                m9aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                f8a f8aVar = m9aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m9aVar.setTranslationY((1.0f - floatValue) * bm.M(8.0f));
                View view = m9aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                q82 q82Var = m9aVar.o0;
                if (q82Var != null) {
                    q82Var.setAlpha(floatValue * floatValue);
                }
                f8aVar.setAlpha(floatValue);
                f8aVar.invalidate();
                m9aVar.invalidate();
                return;
            case 2:
                m9aVar.l();
                return;
            default:
                View view2 = m9aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = nwb.v(nwb.w0(nwb.G8, m9aVar.a1), vo2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = m9aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                q82 q82Var2 = m9aVar.o0;
                if (q82Var2 != null) {
                    q82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
