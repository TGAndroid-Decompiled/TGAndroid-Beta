package defpackage;
public final class m74 implements c0a {
    public final or4 a;
    public long[] c;
    public boolean d;
    public n74 e;
    public boolean f;
    public int h;
    public final fj2 b = new fj2((byte) 26);
    public long n = -9223372036854775807L;

    public m74(n74 n74Var, or4 or4Var, boolean z) {
        this.a = or4Var;
        this.e = n74Var;
        this.c = n74Var.b;
        b(n74Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b(n74 n74Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = n74Var;
        long[] jArr = n74Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = dkc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = dkc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final int m(long j) {
        int max = Math.max(this.h, dkc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            wb3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] u = this.b.u(this.e.a[i2]);
                wb3Var.c(u.length);
                wb3Var.c.put(u);
            }
            wb3Var.e = this.c[i2];
            wb3Var.setFlags(1);
            return -4;
        } else {
            xp4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void f() {
    }
}
