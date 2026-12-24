package defpackage;

import android.view.ViewTreeObserver;
public final class l7 implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final t7 b;

    public l7(t7 t7Var, float f) {
        this.b = t7Var;
        this.a = f;
    }

    @Override
    public final boolean onPreDraw() {
        t7 t7Var = this.b;
        t7Var.e.getViewTreeObserver().removeOnPreDrawListener(this);
        float x = t7Var.e.getX();
        float f = this.a;
        if (x != f) {
            n7 n7Var = t7Var.e;
            n7Var.setTranslationX(f - n7Var.getX());
        }
        t7Var.e.animate().translationX(0.0f).setDuration(250L).setStartDelay(0L).setInterpolator(a73.f).start();
        return true;
    }
}
