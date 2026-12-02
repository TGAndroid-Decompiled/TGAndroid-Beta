package defpackage;

import android.graphics.Bitmap;
public final class sk0 extends tb3 {
    public Bitmap a;
    public final uk0 b;

    public sk0(uk0 uk0Var) {
        this.b = uk0Var;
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
