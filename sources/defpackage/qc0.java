package defpackage;
public class qc0 implements r2a {
    public final byte a;
    public final long b;
    public final Object c;

    public qc0(long j, long j2) {
        t2a t2aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            t2aVar = t2a.c;
        } else {
            t2aVar = new t2a(0L, j2);
        }
        this.c = new q2a(t2aVar, t2aVar);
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
    public final q2a e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                sc0 sc0Var = (sc0) obj;
                q2a b2 = sc0Var.i[0].b(j);
                while (true) {
                    di2[] di2VarArr = sc0Var.i;
                    if (i < di2VarArr.length) {
                        q2a b3 = di2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                hl4 hl4Var = (hl4) obj;
                hl4Var.k.getClass();
                uh2 uh2Var = hl4Var.k;
                long[] jArr = (long[]) uh2Var.b;
                long[] jArr2 = (long[]) uh2Var.c;
                int f = egc.f(jArr, egc.j((hl4Var.e * j) / 1000000, 0L, hl4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = hl4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                t2a t2aVar = new t2a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new q2a(t2aVar, new t2a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new q2a(t2aVar, t2aVar);
            default:
                return (q2a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((hl4) this.c).b();
            default:
                return this.b;
        }
    }

    public qc0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public qc0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
