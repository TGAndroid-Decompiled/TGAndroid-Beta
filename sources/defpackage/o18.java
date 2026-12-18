package defpackage;

import android.view.View;
public final class o18 implements View.OnAttachStateChangeListener {
    public final n18 a;
    public final int b;
    public final v18 c;

    public o18(v18 v18Var, n18 n18Var, int i) {
        this.c = v18Var;
        this.a = n18Var;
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
