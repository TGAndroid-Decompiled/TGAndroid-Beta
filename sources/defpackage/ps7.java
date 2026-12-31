package defpackage;

import android.view.View;
public final class ps7 implements View.OnAttachStateChangeListener {
    public final os7 a;
    public final int b;
    public final ws7 c;

    public ps7(ws7 ws7Var, os7 os7Var, int i) {
        this.c = ws7Var;
        this.a = os7Var;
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
