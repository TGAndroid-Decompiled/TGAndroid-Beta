package defpackage;

import android.view.View;
public final class li6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final mi6 d;
    public long a = System.currentTimeMillis();
    public final ki6 c = new ki6(this, (byte) 0);

    public li6(mi6 mi6Var) {
        this.d = mi6Var;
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
