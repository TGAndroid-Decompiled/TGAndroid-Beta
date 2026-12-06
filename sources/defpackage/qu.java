package defpackage;

import org.telegram.ui.o;
public final class qu extends t8f {
    public final byte a;
    public final o b;

    public qu(o oVar, byte b) {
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
                qy0 qy0Var = oVar.J;
                if (qy0Var != null) {
                    qy0Var.C0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (ul.E3()) {
                    new h41(this.b.h0, null).i(fg6.M0(2131743789, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
