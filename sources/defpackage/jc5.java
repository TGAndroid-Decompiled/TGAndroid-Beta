package defpackage;

import android.view.TextureView;
public final class jc5 implements uk8 {
    public final td5 a;

    public jc5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override
    public final void b(k97 k97Var) {
        td5 td5Var = this.a;
        td5Var.F1.N0(true);
        td5Var.R3.f.r0(ul.M(13.0f), ul.M(13.0f), 0, 0);
        td5Var.b.invalidate();
    }

    @Override
    public final TextureView k() {
        return null;
    }

    @Override
    public final void m(k97 k97Var) {
        this.a.b.invalidate();
    }
}
