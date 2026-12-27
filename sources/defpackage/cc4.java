package defpackage;
public final class cc4 implements uaa {
    public final cx4 a;
    public long[] c;
    public boolean d;
    public dc4 e;
    public boolean f;
    public int h;
    public final sa7 b = new sa7((byte) 29);
    public long n = -9223372036854775807L;

    public cc4(dc4 dc4Var, cx4 cx4Var, boolean z) {
        this.a = cx4Var;
        this.e = dc4Var;
        this.c = dc4Var.b;
        c(dc4Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void c(dc4 dc4Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = dc4Var;
        long[] jArr = dc4Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = ghe.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = ghe.b(jArr, j, false);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int n(long j) {
        int max = Math.max(this.h, ghe.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            te3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] i3 = this.b.i(this.e.a[i2]);
                te3Var.b(i3.length);
                te3Var.c.put(i3);
            }
            te3Var.e = this.c[i2];
            te3Var.setFlags(1);
            return -4;
        } else {
            ti4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void b() {
    }
}
