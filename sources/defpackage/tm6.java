package defpackage;
public final class tm6 extends bs4 {
    public final byte f;

    public tm6(uzb uzbVar, byte b) {
        super(uzbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                uzb uzbVar = this.e;
                int e = uzbVar.e(i, i2, z);
                if (e == -1) {
                    return uzbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final rzb f(int i, rzb rzbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, rzbVar, z);
                rzbVar.f = true;
                return rzbVar;
            default:
                return super.f(i, rzbVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                uzb uzbVar = this.e;
                int k = uzbVar.k(i, i2, z);
                if (k == -1) {
                    return uzbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final tzb m(int i, tzb tzbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, tzbVar, j);
                tzbVar.j = true;
                return tzbVar;
            default:
                return super.m(i, tzbVar, j);
        }
    }
}
