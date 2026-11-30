package defpackage;

import android.view.View;
public final class eq7 implements View.OnAttachStateChangeListener {
    public final dq7 a;
    public final int b;
    public final lq7 c;

    public eq7(lq7 lq7Var, dq7 dq7Var, int i) {
        this.c = lq7Var;
        this.a = dq7Var;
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
