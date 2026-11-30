package defpackage;

import android.view.View;
public final class cj8 implements View.OnAttachStateChangeListener {
    public final dj8 a;

    public cj8(dj8 dj8Var) {
        this.a = dj8Var;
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
