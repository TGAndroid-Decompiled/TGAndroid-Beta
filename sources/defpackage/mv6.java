package defpackage;
public final class mv6 extends tx4 {
    public final byte f;

    public mv6(lbc lbcVar, byte b) {
        super(lbcVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                lbc lbcVar = this.e;
                int e = lbcVar.e(i, i2, z);
                if (e == -1) {
                    return lbcVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final ibc f(int i, ibc ibcVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, ibcVar, z);
                ibcVar.f = true;
                return ibcVar;
            default:
                return super.f(i, ibcVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                lbc lbcVar = this.e;
                int k = lbcVar.k(i, i2, z);
                if (k == -1) {
                    return lbcVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final kbc m(int i, kbc kbcVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, kbcVar, j);
                kbcVar.j = true;
                return kbcVar;
            default:
                return super.m(i, kbcVar, j);
        }
    }
}
