package defpackage;

import android.view.TextureView;
public final class tb5 implements ej8 {
    public final dd5 a;

    public tb5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override
    public final void J(s87 s87Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void o(s87 s87Var) {
        dd5 dd5Var = this.a;
        dd5Var.F1.M0(true);
        dd5Var.R3.f.r0(ol.M(13.0f), ol.M(13.0f), 0, 0);
        dd5Var.b.invalidate();
    }

    @Override
    public final TextureView t() {
        return null;
    }
}
