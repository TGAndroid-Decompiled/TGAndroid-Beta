package defpackage;

import android.view.View;
public final class rt7 implements View.OnAttachStateChangeListener {
    public final qt7 a;
    public final int b;
    public final yt7 c;

    public rt7(yt7 yt7Var, qt7 qt7Var, int i) {
        this.c = yt7Var;
        this.a = qt7Var;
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
