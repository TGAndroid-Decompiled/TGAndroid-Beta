package defpackage;

import android.view.TextureView;
public final class je5 implements rm8 {
    public final sf5 a;

    public je5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override
    public final void h(xa7 xa7Var) {
        sf5 sf5Var = this.a;
        sf5Var.F1.O0(true);
        sf5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        sf5Var.b.invalidate();
    }

    @Override
    public final TextureView m0() {
        return null;
    }

    @Override
    public final void w0(xa7 xa7Var) {
        this.a.b.invalidate();
    }
}
