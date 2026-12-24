package defpackage;

import android.graphics.Bitmap;
public final class qm0 extends df3 {
    public Bitmap a;
    public final sm0 b;

    public qm0(sm0 sm0Var) {
        this.b = sm0Var;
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
