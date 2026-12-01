package defpackage;
public class ad0 implements u3a {
    public final byte a;
    public final long b;
    public final Object c;

    public ad0(long j, long j2) {
        w3a w3aVar;
        this.a = (byte) 2;
        this.b = j;
        if (j2 == 0) {
            w3aVar = w3a.c;
        } else {
            w3aVar = new w3a(0L, j2);
        }
        this.c = new t3a(w3aVar, w3aVar);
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
    public final t3a e(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                cd0 cd0Var = (cd0) obj;
                t3a b2 = cd0Var.i[0].b(j);
                while (true) {
                    wi2[] wi2VarArr = cd0Var.i;
                    if (i < wi2VarArr.length) {
                        t3a b3 = wi2VarArr[i].b(j);
                        if (b3.a.b < b2.a.b) {
                            b2 = b3;
                        }
                        i++;
                    } else {
                        return b2;
                    }
                }
            case 1:
                em4 em4Var = (em4) obj;
                em4Var.k.getClass();
                t07 t07Var = em4Var.k;
                long[] jArr = (long[]) t07Var.b;
                long[] jArr2 = (long[]) t07Var.c;
                int f = mhc.f(jArr, mhc.j((em4Var.e * j) / 1000000, 0L, em4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = em4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                w3a w3aVar = new w3a(j4, j3 + j5);
                if (j4 != j && f != jArr.length - 1) {
                    int i3 = f + 1;
                    return new t3a(w3aVar, new w3a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
                }
                return new t3a(w3aVar, w3aVar);
            default:
                return (t3a) obj;
        }
    }

    @Override
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((em4) this.c).b();
            default:
                return this.b;
        }
    }

    public ad0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public ad0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
