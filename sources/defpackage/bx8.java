package defpackage;

import android.view.View;
public final class bx8 implements View.OnAttachStateChangeListener {
    public final cx8 a;

    public bx8(cx8 cx8Var) {
        this.a = cx8Var;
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
