package defpackage;

import android.view.View;
public final class ck6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final dk6 d;
    public long a = System.currentTimeMillis();
    public final bk6 c = new bk6(this, (byte) 0);

    public ck6(dk6 dk6Var) {
        this.d = dk6Var;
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
