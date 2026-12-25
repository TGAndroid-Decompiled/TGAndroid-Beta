package defpackage;

import android.view.TextureView;
public final class kk5 implements zt8 {
    public final ul5 a;

    public kk5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override
    public final TextureView J() {
        return null;
    }

    @Override
    public final void Y(qh7 qh7Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void t(qh7 qh7Var) {
        ul5 ul5Var = this.a;
        ul5Var.I1.P0(true);
        ul5Var.U3.f.q0(cn.M(13.0f), cn.M(13.0f), 0, 0);
        ul5Var.b.invalidate();
    }
}
