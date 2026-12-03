package defpackage;

import android.view.View;
public final class gm8 implements View.OnAttachStateChangeListener {
    public final hm8 a;

    public gm8(hm8 hm8Var) {
        this.a = hm8Var;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.c.e();
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.a.c.f();
    }
}
