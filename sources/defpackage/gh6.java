package defpackage;

import android.view.View;
public final class gh6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final hh6 d;
    public long a = System.currentTimeMillis();
    public final fh6 c = new fh6(this, (byte) 0);

    public gh6(hh6 hh6Var) {
        this.d = hh6Var;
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
