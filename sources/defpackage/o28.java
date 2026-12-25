package defpackage;

import android.view.View;
public final class o28 implements View.OnAttachStateChangeListener {
    public final n28 a;
    public final int b;
    public final v28 c;

    public o28(v28 v28Var, n28 n28Var, int i) {
        this.c = v28Var;
        this.a = n28Var;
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
