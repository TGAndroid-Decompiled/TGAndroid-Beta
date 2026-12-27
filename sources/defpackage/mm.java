package defpackage;

import android.view.View;
public final class mm implements View.OnLayoutChangeListener {
    public final oo9 a;
    public final Runnable b;

    public mm(oo9 oo9Var, Runnable runnable) {
        this.a = oo9Var;
        this.b = runnable;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.removeOnLayoutChangeListener(this);
        this.b.run();
    }
}
