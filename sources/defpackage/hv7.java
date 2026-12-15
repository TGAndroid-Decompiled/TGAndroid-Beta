package defpackage;

import android.view.View;
public final class hv7 implements View.OnAttachStateChangeListener {
    public final gv7 a;
    public final int b;
    public final ov7 c;

    public hv7(ov7 ov7Var, gv7 gv7Var, int i) {
        this.c = ov7Var;
        this.a = gv7Var;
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
