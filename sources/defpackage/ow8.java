package defpackage;

import android.view.View;
public final class ow8 implements View.OnAttachStateChangeListener {
    public final pw8 a;

    public ow8(pw8 pw8Var) {
        this.a = pw8Var;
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
