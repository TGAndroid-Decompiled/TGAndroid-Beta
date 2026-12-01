package defpackage;

import android.view.View;
public final class ml8 implements View.OnAttachStateChangeListener {
    public final nl8 a;

    public ml8(nl8 nl8Var) {
        this.a = nl8Var;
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
