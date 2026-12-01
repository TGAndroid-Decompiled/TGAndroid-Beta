package defpackage;

import android.view.View;
public final class ql8 implements View.OnAttachStateChangeListener {
    public final rl8 a;

    public ql8(rl8 rl8Var) {
        this.a = rl8Var;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.c.e();
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.a.c.f();
    }
}
