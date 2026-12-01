package defpackage;

import android.view.View;
public final class pl8 implements View.OnAttachStateChangeListener {
    public final ql8 a;

    public pl8(ql8 ql8Var) {
        this.a = ql8Var;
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
