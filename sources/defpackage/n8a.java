package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class n8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final maa b;

    public n8a(maa maaVar, byte b) {
        this.a = b;
        this.b = maaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        maa maaVar = this.b;
        switch (b) {
            case 0:
                maaVar.getClass();
                maaVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                f9a f9aVar = maaVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                maaVar.setTranslationY((1.0f - floatValue) * bm.M(8.0f));
                View view = maaVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                n82 n82Var = maaVar.o0;
                if (n82Var != null) {
                    n82Var.setAlpha(floatValue * floatValue);
                }
                f9aVar.setAlpha(floatValue);
                f9aVar.invalidate();
                maaVar.invalidate();
                return;
            case 2:
                maaVar.l();
                return;
            default:
                View view2 = maaVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = cyb.s(cyb.u0(cyb.A8, maaVar.a1), hp2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = maaVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                n82 n82Var2 = maaVar.o0;
                if (n82Var2 != null) {
                    n82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
