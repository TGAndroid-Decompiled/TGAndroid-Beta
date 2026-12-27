package defpackage;
public final class iv6 extends px4 {
    public final byte f;

    public iv6(awd awdVar, byte b) {
        super(awdVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                awd awdVar = this.e;
                int e = awdVar.e(i, i2, z);
                if (e == -1) {
                    return awdVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final xvd f(int i, xvd xvdVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, xvdVar, z);
                xvdVar.f = true;
                return xvdVar;
            default:
                return super.f(i, xvdVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                awd awdVar = this.e;
                int k = awdVar.k(i, i2, z);
                if (k == -1) {
                    return awdVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final zvd m(int i, zvd zvdVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, zvdVar, j);
                zvdVar.j = true;
                return zvdVar;
            default:
                return super.m(i, zvdVar, j);
        }
    }
}
