package defpackage;

import android.view.View;
public final class hr7 implements View.OnAttachStateChangeListener {
    public final gr7 a;
    public final int b;
    public final or7 c;

    public hr7(or7 or7Var, gr7 gr7Var, int i) {
        this.c = or7Var;
        this.a = gr7Var;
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
