package defpackage;

import android.view.View;
public final class lk8 implements View.OnAttachStateChangeListener {
    public final mk8 a;

    public lk8(mk8 mk8Var) {
        this.a = mk8Var;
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
