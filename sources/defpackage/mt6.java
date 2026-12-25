package defpackage;

import android.view.View;
public final class mt6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final nt6 d;
    public long a = System.currentTimeMillis();
    public final lt6 c = new lt6(this, (byte) 0);

    public mt6(nt6 nt6Var) {
        this.d = nt6Var;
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
