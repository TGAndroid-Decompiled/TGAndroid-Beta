package defpackage;

import android.view.View;
public final class ok6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final pk6 d;
    public long a = System.currentTimeMillis();
    public final nk6 c = new nk6(this, (byte) 0);

    public ok6(pk6 pk6Var) {
        this.d = pk6Var;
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
