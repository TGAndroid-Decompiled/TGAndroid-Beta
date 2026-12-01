package defpackage;

import android.content.Context;
public final class et8 implements m19 {
    public final byte a = 0;
    public final m19 b;
    public final eo3 c;

    public et8(eo3 eo3Var, m19 m19Var) {
        this.c = eo3Var;
        this.b = m19Var;
    }

    @Override
    public final Object mo14get() {
        byte b = this.a;
        eo3 eo3Var = this.c;
        m19 m19Var = this.b;
        switch (b) {
            case 0:
                return new dt8((Context) eo3Var.b, (bic) m19Var.mo14get());
            default:
                return new we9((rr) m19Var.mo14get(), (qy2) eo3Var.b);
        }
    }

    public et8(m19 m19Var, eo3 eo3Var) {
        this.b = m19Var;
        this.c = eo3Var;
    }
}
