package defpackage;

import android.view.View;
public final class ci6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final di6 d;
    public long a = System.currentTimeMillis();
    public final bi6 c = new bi6(this, (byte) 0);

    public ci6(di6 di6Var) {
        this.d = di6Var;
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
