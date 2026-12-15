package defpackage;

import android.view.View;
public final class lv7 implements View.OnAttachStateChangeListener {
    public final kv7 a;
    public final int b;
    public final sv7 c;

    public lv7(sv7 sv7Var, kv7 kv7Var, int i) {
        this.c = sv7Var;
        this.a = kv7Var;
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
