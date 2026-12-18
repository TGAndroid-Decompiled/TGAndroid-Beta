package defpackage;
public class ke0 implements sfa {
    public final byte a;
    public final long b;
    public final Object c;

    public ke0(long j, long j2) {
        ufa ufaVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            ufaVar = ufa.c;
        } else {
            ufaVar = new ufa(0L, j2);
        }
        this.c = new rfa(ufaVar, ufaVar);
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
    public final rfa f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                me0 me0Var = (me0) obj;
                rfa b2 = me0Var.i[0].b(j);
                while (true) {
                    hl2[] hl2VarArr = me0Var.i;
                    if (i < hl2VarArr.length) {
                        rfa b3 = hl2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                wr4 wr4Var = (wr4) obj;
                wr4Var.k.getClass();
                o97 o97Var = wr4Var.k;
                long[] jArr = (long[]) o97Var.a;
                long[] jArr2 = (long[]) o97Var.b;
                int f = ovc.f(jArr, ovc.k((wr4Var.e * j) / 1000000, 0L, wr4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = wr4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                ufa ufaVar = new ufa(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new rfa(ufaVar, new ufa((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new rfa(ufaVar, ufaVar);
            default:
                return (rfa) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((wr4) this.c).b();
            default:
                return this.b;
        }
    }

    public ke0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public ke0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
