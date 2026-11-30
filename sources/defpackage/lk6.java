package defpackage;
public final class lk6 extends aq4 {
    public final byte f;

    public lk6(xvb xvbVar, byte b) {
        super(xvbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                xvb xvbVar = this.e;
                int e = xvbVar.e(i, i2, z);
                if (e == -1) {
                    return xvbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final uvb f(int i, uvb uvbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, uvbVar, z);
                uvbVar.f = true;
                return uvbVar;
            default:
                return super.f(i, uvbVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                xvb xvbVar = this.e;
                int k = xvbVar.k(i, i2, z);
                if (k == -1) {
                    return xvbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final wvb m(int i, wvb wvbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, wvbVar, j);
                wvbVar.j = true;
                return wvbVar;
            default:
                return super.m(i, wvbVar, j);
        }
    }
}
