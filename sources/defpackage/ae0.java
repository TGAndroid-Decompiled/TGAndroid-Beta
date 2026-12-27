package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;
public final class ae0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final ge0 d;

    public ae0(ge0 ge0Var, float f, float f2, boolean z) {
        this.d = ge0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        n4b n4bVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ge0 ge0Var = this.d;
        ge0Var.Q = floatValue;
        float V1 = an.V1(this.a, this.b, floatValue);
        n4bVar = ((e) ge0Var).simpleActionBar;
        n4bVar.setTitlesAlpha(ge0Var.Q);
        if (ge0Var.J && !this.c) {
            ge0Var.x0(false, 1.0f - ge0Var.Q);
        }
        ge0Var.r.setTranslationY(V1);
        ge0Var.y.setTranslationY(V1);
        ge0Var.fragmentView.invalidate();
    }
}
