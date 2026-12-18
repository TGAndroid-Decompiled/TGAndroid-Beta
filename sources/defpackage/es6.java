package defpackage;

import android.view.View;
public final class es6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final fs6 d;
    public long a = System.currentTimeMillis();
    public final ds6 c = new ds6(this, (byte) 0);

    public es6(fs6 fs6Var) {
        this.d = fs6Var;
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
