package defpackage;

import android.view.View;
public final class up8 implements View.OnAttachStateChangeListener {
    public final vp8 a;

    public up8(vp8 vp8Var) {
        this.a = vp8Var;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.c.d();
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.a.c.e();
    }
}
