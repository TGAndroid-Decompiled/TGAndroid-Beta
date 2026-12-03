package defpackage;
public class nd0 implements j4a {
    public final byte a;
    public final long b;
    public final Object c;

    public nd0(long j, long j2) {
        l4a l4aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            l4aVar = l4a.c;
        } else {
            l4aVar = new l4a(0L, j2);
        }
        this.c = new i4a(l4aVar, l4aVar);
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
    public final i4a e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                pd0 pd0Var = (pd0) obj;
                i4a b2 = pd0Var.i[0].b(j);
                while (true) {
                    jj2[] jj2VarArr = pd0Var.i;
                    if (i < jj2VarArr.length) {
                        i4a b3 = jj2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                ym4 ym4Var = (ym4) obj;
                ym4Var.k.getClass();
                m17 m17Var = ym4Var.k;
                long[] jArr = (long[]) m17Var.b;
                long[] jArr2 = (long[]) m17Var.c;
                int f = gic.f(jArr, gic.j((ym4Var.e * j) / 1000000, 0L, ym4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = ym4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                l4a l4aVar = new l4a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new i4a(l4aVar, new l4a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new i4a(l4aVar, l4aVar);
            default:
                return (i4a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((ym4) this.c).b();
            default:
                return this.b;
        }
    }

    public nd0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public nd0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
