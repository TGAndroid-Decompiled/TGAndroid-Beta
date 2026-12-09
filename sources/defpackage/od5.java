package defpackage;

import android.view.TextureView;
public final class od5 implements bm8 {
    public final xe5 a;

    public od5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override
    public final void b(pa7 pa7Var) {
        xe5 xe5Var = this.a;
        xe5Var.F1.N0(true);
        xe5Var.R3.f.r0(bm.M(13.0f), bm.M(13.0f), 0, 0);
        xe5Var.b.invalidate();
    }

    @Override
    public final TextureView j() {
        return null;
    }

    @Override
    public final void l(pa7 pa7Var) {
        this.a.b.invalidate();
    }
}
