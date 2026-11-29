package defpackage;

import android.view.View;
public final class mj8 implements View.OnAttachStateChangeListener {
    public final nj8 a;

    public mj8(nj8 nj8Var) {
        this.a = nj8Var;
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
