package defpackage;

import android.graphics.Bitmap;
public final class fl0 extends bc3 {
    public Bitmap a;
    public final hl0 b;

    public fl0(hl0 hl0Var) {
        this.b = hl0Var;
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
