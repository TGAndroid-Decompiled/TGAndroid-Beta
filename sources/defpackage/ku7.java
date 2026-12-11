package defpackage;

import android.view.View;
public final class ku7 implements View.OnAttachStateChangeListener {
    public final ju7 a;
    public final int b;
    public final ru7 c;

    public ku7(ru7 ru7Var, ju7 ju7Var, int i) {
        this.c = ru7Var;
        this.a = ju7Var;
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
