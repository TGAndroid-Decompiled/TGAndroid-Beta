package defpackage;
public final class dm6 extends qr4 {
    public final byte f;

    public dm6(xxb xxbVar, byte b) {
        super(xxbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                xxb xxbVar = this.e;
                int e = xxbVar.e(i, i2, z);
                if (e == -1) {
                    return xxbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final uxb f(int i, uxb uxbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, uxbVar, z);
                uxbVar.f = true;
                return uxbVar;
            default:
                return super.f(i, uxbVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                xxb xxbVar = this.e;
                int k = xxbVar.k(i, i2, z);
                if (k == -1) {
                    return xxbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final wxb m(int i, wxb wxbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, wxbVar, j);
                wxbVar.j = true;
                return wxbVar;
            default:
                return super.m(i, wxbVar, j);
        }
    }
}
