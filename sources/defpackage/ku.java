package defpackage;

import org.telegram.ui.o;
public final class ku extends u6f {
    public final byte a;
    public final o b;

    public ku(o oVar, byte b) {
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
                ky0 ky0Var = oVar.J;
                if (ky0Var != null) {
                    ky0Var.C0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (ol.D3()) {
                    new b41(this.b.h0, null).i(of6.M0(2131743833, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
