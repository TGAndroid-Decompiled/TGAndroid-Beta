package defpackage;

import android.graphics.Bitmap;
public final class ll0 extends ka3 {
    public Bitmap a;
    public final nl0 b;

    public ll0(nl0 nl0Var) {
        this.b = nl0Var;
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
