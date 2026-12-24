package defpackage;

import android.view.View;
public final class pt6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final qt6 d;
    public long a = System.currentTimeMillis();
    public final ot6 c = new ot6(this, (byte) 0);

    public pt6(qt6 qt6Var) {
        this.d = qt6Var;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.b = true;
        view.post(this.c);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.b = false;
        view.removeCallbacks(this.c);
    }
}
