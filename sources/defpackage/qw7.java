package defpackage;

import android.view.View;
public final class qw7 implements View.OnAttachStateChangeListener {
    public final pw7 a;
    public final int b;
    public final xw7 c;

    public qw7(xw7 xw7Var, pw7 pw7Var, int i) {
        this.c = xw7Var;
        this.a = pw7Var;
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
