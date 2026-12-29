package defpackage;

import android.view.View;
public final class er8 implements View.OnAttachStateChangeListener {
    public final fr8 a;

    public er8(fr8 fr8Var) {
        this.a = fr8Var;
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
