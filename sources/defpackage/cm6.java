package defpackage;
public final class cm6 extends pr4 {
    public final byte f;

    public cm6(wxb wxbVar, byte b) {
        super(wxbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                wxb wxbVar = this.e;
                int e = wxbVar.e(i, i2, z);
                if (e == -1) {
                    return wxbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final txb f(int i, txb txbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, txbVar, z);
                txbVar.f = true;
                return txbVar;
            default:
                return super.f(i, txbVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                wxb wxbVar = this.e;
                int k = wxbVar.k(i, i2, z);
                if (k == -1) {
                    return wxbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final vxb m(int i, vxb vxbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, vxbVar, j);
                vxbVar.j = true;
                return vxbVar;
            default:
                return super.m(i, vxbVar, j);
        }
    }
}
