package defpackage;

import android.view.View;
public final class rp8 implements View.OnAttachStateChangeListener {
    public final sp8 a;

    public rp8(sp8 sp8Var) {
        this.a = sp8Var;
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
