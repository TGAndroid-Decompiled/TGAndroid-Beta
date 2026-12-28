package defpackage;

import android.view.View;
public final class rv7 implements View.OnAttachStateChangeListener {
    public final qv7 a;
    public final int b;
    public final yv7 c;

    public rv7(yv7 yv7Var, qv7 qv7Var, int i) {
        this.c = yv7Var;
        this.a = qv7Var;
        this.b = i;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.c.a(this.a, this.b);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.c.n(this.a, this.b);
    }
}
