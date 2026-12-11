package defpackage;
public final class p74 implements o0a {
    public final sr4 a;
    public long[] c;
    public boolean d;
    public q74 e;
    public boolean f;
    public int h;
    public final jj2 b = new jj2((byte) 26);
    public long n = -9223372036854775807L;

    public p74(q74 q74Var, sr4 sr4Var, boolean z) {
        this.a = sr4Var;
        this.e = q74Var;
        this.c = q74Var.b;
        b(q74Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b(q74 q74Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = q74Var;
        long[] jArr = q74Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = nkc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = nkc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int n(long j) {
        int max = Math.max(this.h, nkc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            zb3Var.setFlags(4);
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
                zb3Var.b(u.length);
                zb3Var.c.put(u);
            }
            zb3Var.e = this.c[i2];
            zb3Var.setFlags(1);
            return -4;
        } else {
            bq4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void f() {
    }
}
