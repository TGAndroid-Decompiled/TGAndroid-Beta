package defpackage;

import android.view.TextureView;
public final class dc5 implements nk8 {
    public final nd5 a;

    public dc5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override
    public final void J(e97 e97Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void q(e97 e97Var) {
        nd5 nd5Var = this.a;
        nd5Var.F1.M0(true);
        nd5Var.R3.f.r0(pl.M(13.0f), pl.M(13.0f), 0, 0);
        nd5Var.b.invalidate();
    }

    @Override
    public final TextureView w() {
        return null;
    }
}
