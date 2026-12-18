package defpackage;

import android.graphics.Bitmap;
public final class ql0 extends zd3 {
    public Bitmap a;
    public final sl0 b;

    public ql0(sl0 sl0Var) {
        this.b = sl0Var;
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
