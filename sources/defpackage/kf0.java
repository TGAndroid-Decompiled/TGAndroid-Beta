package defpackage;
public class kf0 implements iha {
    public final byte a;
    public final long b;
    public final Object c;

    public kf0(long j, long j2) {
        kha khaVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            khaVar = kha.c;
        } else {
            khaVar = new kha(0L, j2);
        }
        this.c = new hha(khaVar, khaVar);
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
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override
    public final hha f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                mf0 mf0Var = (mf0) obj;
                hha b2 = mf0Var.i[0].b(j);
                while (true) {
                    km2[] km2VarArr = mf0Var.i;
                    if (i < km2VarArr.length) {
                        hha b3 = km2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                dt4 dt4Var = (dt4) obj;
                dt4Var.k.getClass();
                ct4 ct4Var = dt4Var.k;
                long[] jArr = (long[]) ct4Var.b;
                long[] jArr2 = (long[]) ct4Var.c;
                int f = ayc.f(jArr, ayc.k((dt4Var.e * j) / 1000000, 0L, dt4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = dt4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                kha khaVar = new kha(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new hha(khaVar, new kha((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new hha(khaVar, khaVar);
            default:
                return (hha) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((dt4) this.c).b();
            default:
                return this.b;
        }
    }

    public kf0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public kf0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
