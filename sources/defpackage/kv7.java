package defpackage;

import android.view.View;
public final class kv7 implements View.OnAttachStateChangeListener {
    public final jv7 a;
    public final int b;
    public final rv7 c;

    public kv7(rv7 rv7Var, jv7 jv7Var, int i) {
        this.c = rv7Var;
        this.a = jv7Var;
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
