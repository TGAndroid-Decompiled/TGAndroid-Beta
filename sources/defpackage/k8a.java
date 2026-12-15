package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class k8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jaa b;

    public k8a(jaa jaaVar, byte b) {
        this.a = b;
        this.b = jaaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.getClass();
                jaaVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                c9a c9aVar = jaaVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jaaVar.setTranslationY((1.0f - floatValue) * bm.M(8.0f));
                View view = jaaVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                n82 n82Var = jaaVar.o0;
                if (n82Var != null) {
                    n82Var.setAlpha(floatValue * floatValue);
                }
                c9aVar.setAlpha(floatValue);
                c9aVar.invalidate();
                jaaVar.invalidate();
                return;
            case 2:
                jaaVar.l();
                return;
            default:
                View view2 = jaaVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = vxb.s(vxb.u0(vxb.A8, jaaVar.a1), hp2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = jaaVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                n82 n82Var2 = jaaVar.o0;
                if (n82Var2 != null) {
                    n82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
