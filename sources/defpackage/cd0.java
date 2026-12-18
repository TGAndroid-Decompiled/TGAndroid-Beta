package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;
public final class cd0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final id0 d;

    public cd0(id0 id0Var, float f, float f2, boolean z) {
        this.d = id0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        z2b z2bVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        id0 id0Var = this.d;
        id0Var.Q = floatValue;
        float U1 = cm.U1(this.a, this.b, floatValue);
        z2bVar = ((e) id0Var).simpleActionBar;
        z2bVar.setTitlesAlpha(id0Var.Q);
        if (id0Var.J && !this.c) {
            id0Var.w0(false, 1.0f - id0Var.Q);
        }
        id0Var.r.setTranslationY(U1);
        id0Var.y.setTranslationY(U1);
        id0Var.fragmentView.invalidate();
    }
}
