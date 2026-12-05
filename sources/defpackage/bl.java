package defpackage;

import android.view.View;
public final class bl implements View.OnLayoutChangeListener {
    public final td9 a;
    public final Runnable b;

    public bl(td9 td9Var, Runnable runnable) {
        this.a = td9Var;
        this.b = runnable;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.removeOnLayoutChangeListener(this);
        this.b.run();
    }
}
