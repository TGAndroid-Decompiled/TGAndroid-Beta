package defpackage;
public class qd0 implements s1a {
    public final byte a;
    public final long b;
    public final Object c;

    public qd0(long j, long j2) {
        u1a u1aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            u1aVar = u1a.c;
        } else {
            u1aVar = new u1a(0L, j2);
        }
        this.c = new r1a(u1aVar, u1aVar);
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
    public final r1a e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                sd0 sd0Var = (sd0) obj;
                r1a b2 = sd0Var.i[0].b(j);
                while (true) {
                    bj2[] bj2VarArr = sd0Var.i;
                    if (i < bj2VarArr.length) {
                        r1a b3 = bj2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                kl4 kl4Var = (kl4) obj;
                kl4Var.k.getClass();
                nz6 nz6Var = kl4Var.k;
                long[] jArr = (long[]) nz6Var.b;
                long[] jArr2 = (long[]) nz6Var.c;
                int f = ifc.f(jArr, ifc.j((kl4Var.e * j) / 1000000, 0L, kl4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = kl4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                u1a u1aVar = new u1a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new r1a(u1aVar, new u1a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new r1a(u1aVar, u1aVar);
            default:
                return (r1a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((kl4) this.c).b();
            default:
                return this.b;
        }
    }

    public qd0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public qd0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
