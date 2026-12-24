package defpackage;
public final class np6 extends vs4 {
    public final byte f;

    public np6(y4c y4cVar, byte b) {
        super(y4cVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                y4c y4cVar = this.e;
                int e = y4cVar.e(i, i2, z);
                if (e == -1) {
                    return y4cVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final v4c f(int i, v4c v4cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, v4cVar, z);
                v4cVar.f = true;
                return v4cVar;
            default:
                return super.f(i, v4cVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                y4c y4cVar = this.e;
                int k = y4cVar.k(i, i2, z);
                if (k == -1) {
                    return y4cVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final x4c m(int i, x4c x4cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, x4cVar, j);
                x4cVar.j = true;
                return x4cVar;
            default:
                return super.m(i, x4cVar, j);
        }
    }
}
