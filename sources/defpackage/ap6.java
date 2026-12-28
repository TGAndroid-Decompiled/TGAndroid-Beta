package defpackage;
public final class ap6 extends qt4 {
    public final byte f;

    public ap6(cne cneVar, byte b) {
        super(cneVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cne cneVar = this.e;
                int e = cneVar.e(i, i2, z);
                if (e == -1) {
                    return cneVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final zme f(int i, zme zmeVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, zmeVar, z);
                zmeVar.f = true;
                return zmeVar;
            default:
                return super.f(i, zmeVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cne cneVar = this.e;
                int k = cneVar.k(i, i2, z);
                if (k == -1) {
                    return cneVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final bne m(int i, bne bneVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, bneVar, j);
                bneVar.j = true;
                return bneVar;
            default:
                return super.m(i, bneVar, j);
        }
    }
}
