package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qc0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final wc0 d;

    public qc0(wc0 wc0Var, float f, float f2, boolean z) {
        this.d = wc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        wc0 wc0Var = this.d;
        wc0Var.O = floatValue;
        float U1 = bm.U1(this.a, this.b, floatValue);
        aVar = ((e) wc0Var).actionBar;
        aVar.getTitleTextView().setAlpha(wc0Var.O);
        if (wc0Var.G && !this.c) {
            wc0Var.n0(false, 1.0f - wc0Var.O);
        }
        wc0Var.r.setTranslationY(U1);
        wc0Var.y.setTranslationY(U1);
        wc0Var.fragmentView.invalidate();
        aVar2 = ((e) wc0Var).actionBar;
        aVar2.invalidate();
    }
}
