package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;
public final class ce0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final ie0 d;

    public ce0(ie0 ie0Var, float f, float f2, boolean z) {
        this.d = ie0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        v4b v4bVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ie0 ie0Var = this.d;
        ie0Var.Q = floatValue;
        float V1 = cn.V1(this.a, this.b, floatValue);
        v4bVar = ((e) ie0Var).simpleActionBar;
        v4bVar.setTitlesAlpha(ie0Var.Q);
        if (ie0Var.J && !this.c) {
            ie0Var.x0(false, 1.0f - ie0Var.Q);
        }
        ie0Var.r.setTranslationY(V1);
        ie0Var.y.setTranslationY(V1);
        ie0Var.fragmentView.invalidate();
    }
}
