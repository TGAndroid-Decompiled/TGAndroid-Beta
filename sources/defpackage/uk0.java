package defpackage;

import android.graphics.Bitmap;
public final class uk0 extends cb3 {
    public Bitmap a;
    public final wk0 b;

    public uk0(wk0 wk0Var) {
        this.b = wk0Var;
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
