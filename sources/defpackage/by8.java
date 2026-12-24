package defpackage;

import android.view.View;
public final class by8 implements View.OnAttachStateChangeListener {
    public final cy8 a;

    public by8(cy8 cy8Var) {
        this.a = cy8Var;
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
