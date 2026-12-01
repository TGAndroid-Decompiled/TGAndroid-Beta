package defpackage;
public final class il6 extends wq4 {
    public final byte f;

    public il6(exb exbVar, byte b) {
        super(exbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                exb exbVar = this.e;
                int e = exbVar.e(i, i2, z);
                if (e == -1) {
                    return exbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final bxb f(int i, bxb bxbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, bxbVar, z);
                bxbVar.f = true;
                return bxbVar;
            default:
                return super.f(i, bxbVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                exb exbVar = this.e;
                int k = exbVar.k(i, i2, z);
                if (k == -1) {
                    return exbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final dxb m(int i, dxb dxbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, dxbVar, j);
                dxbVar.j = true;
                return dxbVar;
            default:
                return super.m(i, dxbVar, j);
        }
    }
}
