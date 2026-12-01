package defpackage;

import android.graphics.Bitmap;
public final class fk0 extends ab3 {
    public Bitmap a;
    public final hk0 b;

    public fk0(hk0 hk0Var) {
        this.b = hk0Var;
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
