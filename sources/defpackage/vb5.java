package defpackage;

import android.view.TextureView;
public final class vb5 implements fj8 {
    public final fd5 a;

    public vb5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override
    public final void J(u87 u87Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void o(u87 u87Var) {
        fd5 fd5Var = this.a;
        fd5Var.F1.M0(true);
        fd5Var.R3.f.r0(pl.M(13.0f), pl.M(13.0f), 0, 0);
        fd5Var.b.invalidate();
    }

    @Override
    public final TextureView t() {
        return null;
    }
}
