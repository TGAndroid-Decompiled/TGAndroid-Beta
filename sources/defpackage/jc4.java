package defpackage;
public final class jc4 implements cba {
    public final ix4 a;
    public long[] c;
    public boolean d;
    public kc4 e;
    public boolean f;
    public int h;
    public final ab7 b = new ab7((byte) 29);
    public long n = -9223372036854775807L;

    public jc4(kc4 kc4Var, ix4 ix4Var, boolean z) {
        this.a = ix4Var;
        this.e = kc4Var;
        this.c = kc4Var.b;
        b(kc4Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b(kc4 kc4Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = kc4Var;
        long[] jArr = kc4Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = ayc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = ayc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int o(long j) {
        int max = Math.max(this.h, ayc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            bf3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] n = this.b.n(this.e.a[i2]);
                bf3Var.b(n.length);
                bf3Var.c.put(n);
            }
            bf3Var.e = this.c[i2];
            bf3Var.setFlags(1);
            return -4;
        } else {
            aj4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void g() {
    }
}
