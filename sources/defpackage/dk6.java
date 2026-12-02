package defpackage;

import android.view.View;
public final class dk6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final ek6 d;
    public long a = System.currentTimeMillis();
    public final ck6 c = new ck6(this, (byte) 0);

    public dk6(ek6 ek6Var) {
        this.d = ek6Var;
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
