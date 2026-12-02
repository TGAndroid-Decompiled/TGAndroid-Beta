package defpackage;
public class nd0 implements k4a {
    public final byte a;
    public final long b;
    public final Object c;

    public nd0(long j, long j2) {
        m4a m4aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            m4aVar = m4a.c;
        } else {
            m4aVar = new m4a(0L, j2);
        }
        this.c = new j4a(m4aVar, m4aVar);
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
    public final j4a e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                pd0 pd0Var = (pd0) obj;
                j4a b2 = pd0Var.i[0].b(j);
                while (true) {
                    jj2[] jj2VarArr = pd0Var.i;
                    if (i < jj2VarArr.length) {
                        j4a b3 = jj2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                zm4 zm4Var = (zm4) obj;
                zm4Var.k.getClass();
                n17 n17Var = zm4Var.k;
                long[] jArr = (long[]) n17Var.b;
                long[] jArr2 = (long[]) n17Var.c;
                int f = hic.f(jArr, hic.j((zm4Var.e * j) / 1000000, 0L, zm4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = zm4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                m4a m4aVar = new m4a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new j4a(m4aVar, new m4a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new j4a(m4aVar, m4aVar);
            default:
                return (j4a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((zm4) this.c).b();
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
