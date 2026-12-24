package defpackage;

import android.view.View;
public final class nr8 implements View.OnAttachStateChangeListener {
    public final or8 a;

    public nr8(or8 or8Var) {
        this.a = or8Var;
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
