package defpackage;
public final class db4 implements o9a {
    public final ew4 a;
    public long[] c;
    public boolean d;
    public eb4 e;
    public boolean f;
    public int h;
    public final bb4 b = new bb4((byte) 0);
    public long n = -9223372036854775807L;

    public db4(eb4 eb4Var, ew4 ew4Var, boolean z) {
        this.a = ew4Var;
        this.e = eb4Var;
        this.c = eb4Var.b;
        c(eb4Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            xd3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] h = this.b.h(this.e.a[i2]);
                xd3Var.c(h.length);
                xd3Var.c.put(h);
            }
            xd3Var.e = this.c[i2];
            xd3Var.setFlags(1);
            return -4;
        } else {
            bb4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    public final void c(eb4 eb4Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = eb4Var;
        long[] jArr = eb4Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = ovc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = ovc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final int p(long j) {
        int max = Math.max(this.h, ovc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final void g() {
    }
}
