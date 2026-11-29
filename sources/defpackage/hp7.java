package defpackage;

import android.view.View;
public final class hp7 implements View.OnAttachStateChangeListener {
    public final gp7 a;
    public final int b;
    public final op7 c;

    public hp7(op7 op7Var, gp7 gp7Var, int i) {
        this.c = op7Var;
        this.a = gp7Var;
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
