package defpackage;
public final class hj6 extends vp4 {
    public final byte f;

    public hj6(qub qubVar, byte b) {
        super(qubVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                qub qubVar = this.e;
                int e = qubVar.e(i, i2, z);
                if (e == -1) {
                    return qubVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final nub f(int i, nub nubVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, nubVar, z);
                nubVar.f = true;
                return nubVar;
            default:
                return super.f(i, nubVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                qub qubVar = this.e;
                int k = qubVar.k(i, i2, z);
                if (k == -1) {
                    return qubVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final pub m(int i, pub pubVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, pubVar, j);
                pubVar.j = true;
                return pubVar;
            default:
                return super.m(i, pubVar, j);
        }
    }
}
