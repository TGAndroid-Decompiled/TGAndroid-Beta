package defpackage;

import android.view.View;
public final class dr7 implements View.OnAttachStateChangeListener {
    public final cr7 a;
    public final int b;
    public final kr7 c;

    public dr7(kr7 kr7Var, cr7 cr7Var, int i) {
        this.c = kr7Var;
        this.a = cr7Var;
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
