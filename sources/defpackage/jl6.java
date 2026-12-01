package defpackage;
public final class jl6 extends xq4 {
    public final byte f;

    public jl6(cxb cxbVar, byte b) {
        super(cxbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cxb cxbVar = this.e;
                int e = cxbVar.e(i, i2, z);
                if (e == -1) {
                    return cxbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final zwb f(int i, zwb zwbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, zwbVar, z);
                zwbVar.f = true;
                return zwbVar;
            default:
                return super.f(i, zwbVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cxb cxbVar = this.e;
                int k = cxbVar.k(i, i2, z);
                if (k == -1) {
                    return cxbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final bxb m(int i, bxb bxbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, bxbVar, j);
                bxbVar.j = true;
                return bxbVar;
            default:
                return super.m(i, bxbVar, j);
        }
    }
}
