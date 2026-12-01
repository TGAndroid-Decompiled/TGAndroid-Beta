package defpackage;

import android.view.View;
public final class ij6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final jj6 d;
    public long a = System.currentTimeMillis();
    public final hj6 c = new hj6(this, (byte) 0);

    public ij6(jj6 jj6Var) {
        this.d = jj6Var;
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
