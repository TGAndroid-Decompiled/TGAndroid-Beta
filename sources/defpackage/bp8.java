package defpackage;

import android.view.View;
public final class bp8 implements View.OnAttachStateChangeListener {
    public final cp8 a;

    public bp8(cp8 cp8Var) {
        this.a = cp8Var;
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
