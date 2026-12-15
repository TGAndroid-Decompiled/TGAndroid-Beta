package defpackage;
public final class uo6 extends ss4 {
    public final byte f;

    public uo6(a2c a2cVar, byte b) {
        super(a2cVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                a2c a2cVar = this.e;
                int e = a2cVar.e(i, i2, z);
                if (e == -1) {
                    return a2cVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final x1c f(int i, x1c x1cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, x1cVar, z);
                x1cVar.f = true;
                return x1cVar;
            default:
                return super.f(i, x1cVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                a2c a2cVar = this.e;
                int k = a2cVar.k(i, i2, z);
                if (k == -1) {
                    return a2cVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final z1c m(int i, z1c z1cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, z1cVar, j);
                z1cVar.j = true;
                return z1cVar;
            default:
                return super.m(i, z1cVar, j);
        }
    }
}
