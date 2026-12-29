package defpackage;

import android.graphics.Bitmap;
public final class rl0 extends zb3 {
    public Bitmap a;
    public final tl0 b;

    public rl0(tl0 tl0Var) {
        this.b = tl0Var;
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
