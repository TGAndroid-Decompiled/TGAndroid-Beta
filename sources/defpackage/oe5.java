package defpackage;

import android.view.TextureView;
public final class oe5 implements xm8 {
    public final xf5 a;

    public oe5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override
    public final void h(db7 db7Var) {
        xf5 xf5Var = this.a;
        xf5Var.F1.O0(true);
        xf5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        xf5Var.b.invalidate();
    }

    @Override
    public final TextureView m0() {
        return null;
    }

    @Override
    public final void w0(db7 db7Var) {
        this.a.b.invalidate();
    }
}
