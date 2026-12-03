package defpackage;

import android.view.View;
public final class ek6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final fk6 d;
    public long a = System.currentTimeMillis();
    public final dk6 c = new dk6(this, (byte) 0);

    public ek6(fk6 fk6Var) {
        this.d = fk6Var;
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
