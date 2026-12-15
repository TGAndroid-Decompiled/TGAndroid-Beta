package defpackage;

import android.view.View;
public final class vp8 implements View.OnAttachStateChangeListener {
    public final wp8 a;

    public vp8(wp8 wp8Var) {
        this.a = wp8Var;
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
