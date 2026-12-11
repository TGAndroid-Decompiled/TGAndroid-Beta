package defpackage;

import org.telegram.ui.o;
public final class uu extends h9f {
    public final byte a;
    public final o b;

    public uu(o oVar, byte b) {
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
                vy0 vy0Var = oVar.J;
                if (vy0Var != null) {
                    vy0Var.C0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (am.F3()) {
                    new m41(this.b.h0, null).i(jh6.M0(2131743766, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
