package defpackage;

import android.view.View;
public final class un8 implements View.OnAttachStateChangeListener {
    public final vn8 a;

    public un8(vn8 vn8Var) {
        this.a = vn8Var;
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
