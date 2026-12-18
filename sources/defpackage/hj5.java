package defpackage;

import android.view.TextureView;
public final class hj5 implements nt8 {
    public final rk5 a;

    public hj5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final TextureView N() {
        return null;
    }

    @Override
    public final void i0(ug7 ug7Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void l(ug7 ug7Var) {
        rk5 rk5Var = this.a;
        rk5Var.I1.O0(true);
        rk5Var.U3.f.q0(cm.M(13.0f), cm.M(13.0f), 0, 0);
        rk5Var.b.invalidate();
    }
}
