package defpackage;

import android.view.View;
public final class ro8 implements View.OnAttachStateChangeListener {
    public final so8 a;

    public ro8(so8 so8Var) {
        this.a = so8Var;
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
