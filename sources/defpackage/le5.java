package defpackage;

import android.view.TextureView;
public final class le5 implements um8 {
    public final uf5 a;

    public le5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override
    public final void h(ab7 ab7Var) {
        uf5 uf5Var = this.a;
        uf5Var.F1.O0(true);
        uf5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        uf5Var.b.invalidate();
    }

    @Override
    public final TextureView m0() {
        return null;
    }

    @Override
    public final void w0(ab7 ab7Var) {
        this.a.b.invalidate();
    }
}
