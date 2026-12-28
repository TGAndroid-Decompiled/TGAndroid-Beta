package defpackage;

import android.view.View;
public final class mp8 implements View.OnAttachStateChangeListener {
    public final np8 a;

    public mp8(np8 np8Var) {
        this.a = np8Var;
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
