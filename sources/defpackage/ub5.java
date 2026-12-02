package defpackage;

import android.view.TextureView;
public final class ub5 implements fj8 {
    public final ed5 a;

    public ub5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void J(t87 t87Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void o(t87 t87Var) {
        ed5 ed5Var = this.a;
        ed5Var.F1.M0(true);
        ed5Var.R3.f.r0(ol.M(13.0f), ol.M(13.0f), 0, 0);
        ed5Var.b.invalidate();
    }

    @Override
    public final TextureView t() {
        return null;
    }
}
