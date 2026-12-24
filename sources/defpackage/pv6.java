package defpackage;
public final class pv6 extends vx4 {
    public final byte f;

    public pv6(wcc wccVar, byte b) {
        super(wccVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                wcc wccVar = this.e;
                int e = wccVar.e(i, i2, z);
                if (e == -1) {
                    return wccVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final tcc f(int i, tcc tccVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, tccVar, z);
                tccVar.f = true;
                return tccVar;
            default:
                return super.f(i, tccVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                wcc wccVar = this.e;
                int k = wccVar.k(i, i2, z);
                if (k == -1) {
                    return wccVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final vcc m(int i, vcc vccVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, vccVar, j);
                vccVar.j = true;
                return vccVar;
            default:
                return super.m(i, vccVar, j);
        }
    }
}
