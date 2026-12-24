package defpackage;

import android.graphics.Bitmap;
public final class el0 extends kc3 {
    public Bitmap a;
    public final gl0 b;

    public el0(gl0 gl0Var) {
        this.b = gl0Var;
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
