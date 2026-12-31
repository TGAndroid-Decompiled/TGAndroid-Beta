package defpackage;

import android.view.View;
public final class fk6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final gk6 d;
    public long a = System.currentTimeMillis();
    public final ek6 c = new ek6(this, (byte) 0);

    public fk6(gk6 gk6Var) {
        this.d = gk6Var;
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
