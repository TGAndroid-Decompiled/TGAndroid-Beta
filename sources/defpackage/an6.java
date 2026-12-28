package defpackage;

import android.view.View;
public final class an6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final bn6 d;
    public long a = System.currentTimeMillis();
    public final zm6 c = new zm6(this, (byte) 0);

    public an6(bn6 bn6Var) {
        this.d = bn6Var;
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
