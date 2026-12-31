package defpackage;
public final class em6 extends dr4 {
    public final byte f;

    public em6(zye zyeVar, byte b) {
        super(zyeVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                zye zyeVar = this.e;
                int e = zyeVar.e(i, i2, z);
                if (e == -1) {
                    return zyeVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final wye f(int i, wye wyeVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, wyeVar, z);
                wyeVar.f = true;
                return wyeVar;
            default:
                return super.f(i, wyeVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                zye zyeVar = this.e;
                int k = zyeVar.k(i, i2, z);
                if (k == -1) {
                    return zyeVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final yye m(int i, yye yyeVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, yyeVar, j);
                yyeVar.j = true;
                return yyeVar;
            default:
                return super.m(i, yyeVar, j);
        }
    }
}
