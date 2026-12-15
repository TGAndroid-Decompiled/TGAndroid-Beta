package defpackage;

import android.view.View;
public final class um6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final vm6 d;
    public long a = System.currentTimeMillis();
    public final tm6 c = new tm6(this, (byte) 0);

    public um6(vm6 vm6Var) {
        this.d = vm6Var;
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
