package defpackage;

import android.view.View;
public final class c38 implements View.OnAttachStateChangeListener {
    public final b38 a;
    public final int b;
    public final j38 c;

    public c38(j38 j38Var, b38 b38Var, int i) {
        this.c = j38Var;
        this.a = b38Var;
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
