package defpackage;

import android.view.TextureView;
public final class fk5 implements vu8 {
    public final pl5 a;

    public fk5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final void M(vh7 vh7Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void k(vh7 vh7Var) {
        pl5 pl5Var = this.a;
        pl5Var.I1.P0(true);
        pl5Var.U3.f.q0(an.M(13.0f), an.M(13.0f), 0, 0);
        pl5Var.b.invalidate();
    }

    @Override
    public final TextureView z() {
        return null;
    }
}
