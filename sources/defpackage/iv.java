package defpackage;

import org.telegram.ui.l;
public final class iv extends oci {
    public final byte a;
    public final l b;

    public iv(l lVar, byte b) {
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
                sy0 sy0Var = lVar.M;
                if (sy0Var != null) {
                    sy0Var.F0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (pm.H3()) {
                    new j41(this.b.k0, null).i(rf6.M0(2131743607, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
