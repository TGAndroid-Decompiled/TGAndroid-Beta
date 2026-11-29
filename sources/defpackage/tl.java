package defpackage;

import android.view.View;
public final class tl implements View.OnLayoutChangeListener {
    public final u99 a;
    public final Runnable b;

    public tl(u99 u99Var, Runnable runnable) {
        this.a = u99Var;
        this.b = runnable;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.removeOnLayoutChangeListener(this);
        this.b.run();
    }
}
