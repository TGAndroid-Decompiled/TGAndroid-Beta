package defpackage;
public final class i74 implements ky9 {
    public final dr4 a;
    public long[] c;
    public boolean d;
    public j74 e;
    public boolean f;
    public int h;
    public final aj2 b = new aj2((byte) 27);
    public long n = -9223372036854775807L;

    public i74(j74 j74Var, dr4 dr4Var, boolean z) {
        this.a = dr4Var;
        this.e = j74Var;
        this.c = j74Var.b;
        b(j74Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b(j74 j74Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = j74Var;
        long[] jArr = j74Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = hic.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = hic.b(jArr, j, false);
        }
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final int m(long j) {
        int max = Math.max(this.h, hic.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            rb3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] v = this.b.v(this.e.a[i2]);
                rb3Var.c(v.length);
                rb3Var.c.put(v);
            }
            rb3Var.e = this.c[i2];
            rb3Var.setFlags(1);
            return -4;
        } else {
            em4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void g() {
    }
}
