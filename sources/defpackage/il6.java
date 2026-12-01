package defpackage;
public final class il6 extends wq4 {
    public final byte f;

    public il6(zwb zwbVar, byte b) {
        super(zwbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                zwb zwbVar = this.e;
                int e = zwbVar.e(i, i2, z);
                if (e == -1) {
                    return zwbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final wwb f(int i, wwb wwbVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, wwbVar, z);
                wwbVar.f = true;
                return wwbVar;
            default:
                return super.f(i, wwbVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                zwb zwbVar = this.e;
                int k = zwbVar.k(i, i2, z);
                if (k == -1) {
                    return zwbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final ywb m(int i, ywb ywbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, ywbVar, j);
                ywbVar.j = true;
                return ywbVar;
            default:
                return super.m(i, ywbVar, j);
        }
    }
}
