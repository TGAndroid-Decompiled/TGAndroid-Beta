package defpackage;
public class pe0 implements b9a {
    public final byte a;
    public final long b;
    public final Object c;

    public pe0(long j, long j2) {
        d9a d9aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            d9aVar = d9a.c;
        } else {
            d9aVar = new d9a(0L, j2);
        }
        this.c = new a9a(d9aVar, d9aVar);
    }

    @Override
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override
    public final a9a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                re0 re0Var = (re0) obj;
                a9a b2 = re0Var.i[0].b(j);
                while (true) {
                    pj2[] pj2VarArr = re0Var.i;
                    if (i < pj2VarArr.length) {
                        a9a b3 = pj2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                zo4 zo4Var = (zo4) obj;
                zo4Var.k.getClass();
                kf4 kf4Var = zo4Var.k;
                long[] jArr = (long[]) kf4Var.b;
                long[] jArr2 = (long[]) kf4Var.c;
                int f = lbf.f(jArr, lbf.k((zo4Var.e * j) / 1000000, 0L, zo4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = zo4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                d9a d9aVar = new d9a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new a9a(d9aVar, new d9a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new a9a(d9aVar, d9aVar);
            default:
                return (a9a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((zo4) this.c).b();
            default:
                return this.b;
        }
    }

    public pe0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public pe0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
