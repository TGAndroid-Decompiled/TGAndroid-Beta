package defpackage;

import org.telegram.ui.l;
public final class hv extends v3i {
    public final byte a;
    public final l b;

    public hv(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    lVar.l0.h(false);
                    return;
                }
                return;
            default:
                dz0 dz0Var = lVar.M;
                if (dz0Var != null) {
                    dz0Var.F0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (nm.H3()) {
                    new v41(this.b.k0, null).i(fj6.M0(2131743609, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
