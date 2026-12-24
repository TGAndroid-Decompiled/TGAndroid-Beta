package defpackage;

import org.telegram.ui.o;
public final class vu extends uef {
    public final byte a;
    public final o b;

    public vu(o oVar, byte b) {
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
                ry0 ry0Var = oVar.J;
                if (ry0Var != null) {
                    ry0Var.C0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (bm.G3()) {
                    new j41(this.b.h0, null).i(wi6.M0(2131743671, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
