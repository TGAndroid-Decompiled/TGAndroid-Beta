package defpackage;

import android.view.TextureView;
public final class od5 implements rl8 {
    public final xe5 a;

    public od5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override
    public final void B(ca7 ca7Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void l(ca7 ca7Var) {
        xe5 xe5Var = this.a;
        xe5Var.F1.N0(true);
        xe5Var.R3.f.r0(am.M(13.0f), am.M(13.0f), 0, 0);
        xe5Var.b.invalidate();
    }

    @Override
    public final TextureView v() {
        return null;
    }
}
