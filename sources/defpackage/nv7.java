package defpackage;

import android.view.View;
public final class nv7 implements View.OnAttachStateChangeListener {
    public final mv7 a;
    public final int b;
    public final uv7 c;

    public nv7(uv7 uv7Var, mv7 mv7Var, int i) {
        this.c = uv7Var;
        this.a = mv7Var;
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
