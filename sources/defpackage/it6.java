package defpackage;

import android.view.View;
public final class it6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final jt6 d;
    public long a = System.currentTimeMillis();
    public final ht6 c = new ht6(this, (byte) 0);

    public it6(jt6 jt6Var) {
        this.d = jt6Var;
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
