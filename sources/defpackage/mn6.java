package defpackage;

import android.view.View;
public final class mn6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final nn6 d;
    public long a = System.currentTimeMillis();
    public final ln6 c = new ln6(this, (byte) 0);

    public mn6(nn6 nn6Var) {
        this.d = nn6Var;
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
