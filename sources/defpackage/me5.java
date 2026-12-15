package defpackage;

import android.view.TextureView;
public final class me5 implements vm8 {
    public final vf5 a;

    public me5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override
    public final void h(bb7 bb7Var) {
        vf5 vf5Var = this.a;
        vf5Var.F1.O0(true);
        vf5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        vf5Var.b.invalidate();
    }

    @Override
    public final TextureView m0() {
        return null;
    }

    @Override
    public final void w0(bb7 bb7Var) {
        this.a.b.invalidate();
    }
}
