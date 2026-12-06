package defpackage;

import android.view.View;
public final class tk6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final uk6 d;
    public long a = System.currentTimeMillis();
    public final sk6 c = new sk6(this, (byte) 0);

    public tk6(uk6 uk6Var) {
        this.d = uk6Var;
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
