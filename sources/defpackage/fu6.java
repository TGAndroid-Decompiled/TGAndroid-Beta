package defpackage;
public final class fu6 extends rw4 {
    public final byte f;

    public fu6(uac uacVar, byte b) {
        super(uacVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                uac uacVar = this.e;
                int e = uacVar.e(i, i2, z);
                if (e == -1) {
                    return uacVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final rac f(int i, rac racVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, racVar, z);
                racVar.f = true;
                return racVar;
            default:
                return super.f(i, racVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                uac uacVar = this.e;
                int k = uacVar.k(i, i2, z);
                if (k == -1) {
                    return uacVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final tac m(int i, tac tacVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, tacVar, j);
                tacVar.j = true;
                return tacVar;
            default:
                return super.m(i, tacVar, j);
        }
    }
}
