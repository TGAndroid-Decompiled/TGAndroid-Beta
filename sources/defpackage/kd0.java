package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;
public final class kd0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final qd0 d;

    public kd0(qd0 qd0Var, float f, float f2, boolean z) {
        this.d = qd0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        mta mtaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        qd0 qd0Var = this.d;
        qd0Var.Q = floatValue;
        float V1 = nm.V1(this.a, this.b, floatValue);
        mtaVar = ((e) qd0Var).simpleActionBar;
        mtaVar.setTitlesAlpha(qd0Var.Q);
        if (qd0Var.J && !this.c) {
            qd0Var.x0(false, 1.0f - qd0Var.Q);
        }
        qd0Var.r.setTranslationY(V1);
        qd0Var.y.setTranslationY(V1);
        qd0Var.fragmentView.invalidate();
    }
}
