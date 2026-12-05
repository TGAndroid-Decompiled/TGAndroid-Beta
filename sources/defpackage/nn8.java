package defpackage;

import android.view.View;
public final class nn8 implements View.OnAttachStateChangeListener {
    public final on8 a;

    public nn8(on8 on8Var) {
        this.a = on8Var;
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
