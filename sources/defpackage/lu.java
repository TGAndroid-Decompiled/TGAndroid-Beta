package defpackage;

import org.telegram.ui.o;
public final class lu extends u6f {
    public final byte a;
    public final o b;

    public lu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    oVar.i0.h(false);
                    return;
                }
                return;
            default:
                ly0 ly0Var = oVar.J;
                if (ly0Var != null) {
                    ly0Var.C0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (pl.E3()) {
                    new c41(this.b.h0, null).i(qf6.M0(2131743831, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
