package defpackage;

import android.view.View;
public final class sk implements View.OnLayoutChangeListener {
    public final qb9 a;
    public final Runnable b;

    public sk(qb9 qb9Var, Runnable runnable) {
        this.a = qb9Var;
        this.b = runnable;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.removeOnLayoutChangeListener(this);
        this.b.run();
    }
}
