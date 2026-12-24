package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class laa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jca b;

    public laa(jca jcaVar, byte b) {
        this.a = b;
        this.b = jcaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jca jcaVar = this.b;
        switch (b) {
            case 0:
                jcaVar.getClass();
                jcaVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                dba dbaVar = jcaVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jcaVar.setTranslationY((1.0f - floatValue) * bm.M(8.0f));
                View view = jcaVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                i82 i82Var = jcaVar.o0;
                if (i82Var != null) {
                    i82Var.setAlpha(floatValue * floatValue);
                }
                dbaVar.setAlpha(floatValue);
                dbaVar.invalidate();
                jcaVar.invalidate();
                return;
            case 2:
                jcaVar.k();
                return;
            default:
                View view2 = jcaVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = p0c.s(p0c.u0(p0c.A8, jcaVar.a1), fp2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = jcaVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                i82 i82Var2 = jcaVar.o0;
                if (i82Var2 != null) {
                    i82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
