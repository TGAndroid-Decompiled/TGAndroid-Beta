package defpackage;

import android.view.View;
public final class gl implements View.OnLayoutChangeListener {
    public final ce9 a;
    public final Runnable b;

    public gl(ce9 ce9Var, Runnable runnable) {
        this.a = ce9Var;
        this.b = runnable;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.removeOnLayoutChangeListener(this);
        this.b.run();
    }
}
