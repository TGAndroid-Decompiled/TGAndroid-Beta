package defpackage;

import android.view.View;
public final class km8 implements View.OnAttachStateChangeListener {
    public final lm8 a;

    public km8(lm8 lm8Var) {
        this.a = lm8Var;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.c.d();
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.a.c.e();
    }
}
