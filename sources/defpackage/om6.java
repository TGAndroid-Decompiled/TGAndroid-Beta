package defpackage;
public final class om6 extends zr4 {
    public final byte f;

    public om6(nzb nzbVar, byte b) {
        super(nzbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                nzb nzbVar = this.e;
                int e = nzbVar.e(i, i2, z);
                if (e == -1) {
                    return nzbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final kzb f(int i, kzb kzbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, kzbVar, z);
                kzbVar.f = true;
                return kzbVar;
            default:
                return super.f(i, kzbVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                nzb nzbVar = this.e;
                int k = nzbVar.k(i, i2, z);
                if (k == -1) {
                    return nzbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final mzb m(int i, mzb mzbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, mzbVar, j);
                mzbVar.j = true;
                return mzbVar;
            default:
                return super.m(i, mzbVar, j);
        }
    }
}
