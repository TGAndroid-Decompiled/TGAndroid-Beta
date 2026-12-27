package defpackage;

import android.graphics.Bitmap;
public final class nm0 extends ve3 {
    public Bitmap a;
    public final pm0 b;

    public nm0(pm0 pm0Var) {
        this.b = pm0Var;
    }

    @Override
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override
    public final void release() {
        this.b.o(this);
    }
}
