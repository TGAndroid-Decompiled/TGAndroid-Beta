package defpackage;

import android.view.View;
public final class gr7 implements View.OnAttachStateChangeListener {
    public final fr7 a;
    public final int b;
    public final nr7 c;

    public gr7(nr7 nr7Var, fr7 fr7Var, int i) {
        this.c = nr7Var;
        this.a = fr7Var;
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
