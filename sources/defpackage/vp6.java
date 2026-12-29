package defpackage;
public final class vp6 extends rt4 {
    public final byte f;

    public vp6(dqe dqeVar, byte b) {
        super(dqeVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                dqe dqeVar = this.e;
                int e = dqeVar.e(i, i2, z);
                if (e == -1) {
                    return dqeVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final aqe f(int i, aqe aqeVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, aqeVar, z);
                aqeVar.f = true;
                return aqeVar;
            default:
                return super.f(i, aqeVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                dqe dqeVar = this.e;
                int k = dqeVar.k(i, i2, z);
                if (k == -1) {
                    return dqeVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final cqe m(int i, cqe cqeVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, cqeVar, j);
                cqeVar.j = true;
                return cqeVar;
            default:
                return super.m(i, cqeVar, j);
        }
    }
}
