package defpackage;
public final class q74 implements x0a {
    public final ur4 a;
    public long[] c;
    public boolean d;
    public r74 e;
    public boolean f;
    public int h;
    public final jj2 b = new jj2((byte) 26);
    public long n = -9223372036854775807L;

    public q74(r74 r74Var, ur4 ur4Var, boolean z) {
        this.a = ur4Var;
        this.e = r74Var;
        this.c = r74Var.b;
        b(r74Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b(r74 r74Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = r74Var;
        long[] jArr = r74Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = wkc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = wkc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int n(long j) {
        int max = Math.max(this.h, wkc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            bc3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] k = this.b.k(this.e.a[i2]);
                bc3Var.b(k.length);
                bc3Var.c.put(k);
            }
            bc3Var.e = this.c[i2];
            bc3Var.setFlags(1);
            return -4;
        } else {
            dq4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void f() {
    }
}
