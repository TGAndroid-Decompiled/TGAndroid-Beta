package defpackage;
public class if0 implements aha {
    public final byte a;
    public final long b;
    public final Object c;

    public if0(long j, long j2) {
        cha chaVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            chaVar = cha.c;
        } else {
            chaVar = new cha(0L, j2);
        }
        this.c = new zga(chaVar, chaVar);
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
    public final zga e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                kf0 kf0Var = (kf0) obj;
                zga b2 = kf0Var.i[0].b(j);
                while (true) {
                    cm2[] cm2VarArr = kf0Var.i;
                    if (i < cm2VarArr.length) {
                        zga b3 = cm2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                vs4 vs4Var = (vs4) obj;
                vs4Var.k.getClass();
                us4 us4Var = vs4Var.k;
                long[] jArr = (long[]) us4Var.b;
                long[] jArr2 = (long[]) us4Var.c;
                int f = ghe.f(jArr, ghe.k((vs4Var.e * j) / 1000000, 0L, vs4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = vs4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                cha chaVar = new cha(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new zga(chaVar, new cha((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new zga(chaVar, chaVar);
            default:
                return (zga) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((vs4) this.c).b();
            default:
                return this.b;
        }
    }

    public if0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public if0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
