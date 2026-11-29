package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ic0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final oc0 d;

    public ic0(oc0 oc0Var, float f, float f2, boolean z) {
        this.d = oc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        oc0 oc0Var = this.d;
        oc0Var.O = floatValue;
        float R1 = hm.R1(this.a, this.b, floatValue);
        aVar = ((e) oc0Var).actionBar;
        aVar.getTitleTextView().setAlpha(oc0Var.O);
        if (oc0Var.G && !this.c) {
            oc0Var.n0(false, 1.0f - oc0Var.O);
        }
        oc0Var.r.setTranslationY(R1);
        oc0Var.y.setTranslationY(R1);
        oc0Var.fragmentView.invalidate();
        aVar2 = ((e) oc0Var).actionBar;
        aVar2.invalidate();
    }
}
