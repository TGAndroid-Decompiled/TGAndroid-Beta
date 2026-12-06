package defpackage;
public class td0 implements c6a {
    public final byte a;
    public final long b;
    public final Object c;

    public td0(long j, long j2) {
        e6a e6aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            e6aVar = e6a.c;
        } else {
            e6aVar = new e6a(0L, j2);
        }
        this.c = new b6a(e6aVar, e6aVar);
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return false;
    }

    @Override
    public final b6a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                vd0 vd0Var = (vd0) obj;
                b6a b2 = vd0Var.i[0].b(j);
                while (true) {
                    oj2[] oj2VarArr = vd0Var.i;
                    if (i < oj2VarArr.length) {
                        b6a b3 = oj2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                kn4 kn4Var = (kn4) obj;
                kn4Var.k.getClass();
                e27 e27Var = kn4Var.k;
                long[] jArr = (long[]) e27Var.b;
                long[] jArr2 = (long[]) e27Var.c;
                int f = dkc.f(jArr, dkc.j((kn4Var.e * j) / 1000000, 0L, kn4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = kn4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                e6a e6aVar = new e6a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new b6a(e6aVar, new e6a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new b6a(e6aVar, e6aVar);
            default:
                return (b6a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((kn4) this.c).b();
            default:
                return this.b;
        }
    }

    public td0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public td0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
