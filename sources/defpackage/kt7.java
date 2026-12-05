package defpackage;

import android.view.View;
public final class kt7 implements View.OnAttachStateChangeListener {
    public final jt7 a;
    public final int b;
    public final rt7 c;

    public kt7(rt7 rt7Var, jt7 jt7Var, int i) {
        this.c = rt7Var;
        this.a = jt7Var;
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
