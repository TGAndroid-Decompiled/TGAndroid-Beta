package defpackage;

import android.view.View;
public final class jj6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final kj6 d;
    public long a = System.currentTimeMillis();
    public final ij6 c = new ij6(this, (byte) 0);

    public jj6(kj6 kj6Var) {
        this.d = kj6Var;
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
