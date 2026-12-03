package defpackage;

import android.view.View;
public final class fm8 implements View.OnAttachStateChangeListener {
    public final gm8 a;

    public fm8(gm8 gm8Var) {
        this.a = gm8Var;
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
