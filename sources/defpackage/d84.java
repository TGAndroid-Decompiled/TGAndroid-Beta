package defpackage;
public final class d84 implements t3a {
    public final is4 a;
    public long[] c;
    public boolean d;
    public e84 e;
    public boolean f;
    public int h;
    public final vj2 b = new vj2((byte) 27);
    public long n = -9223372036854775807L;

    public d84(e84 e84Var, is4 is4Var, boolean z) {
        this.a = is4Var;
        this.e = e84Var;
        this.c = e84Var.b;
        b(e84Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b(e84 e84Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = e84Var;
        long[] jArr = e84Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = spc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = spc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int o(long j) {
        int max = Math.max(this.h, spc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            ic3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] H = this.b.H(this.e.a[i2]);
                ic3Var.c(H.length);
                ic3Var.c.put(H);
            }
            ic3Var.e = this.c[i2];
            ic3Var.setFlags(1);
            return -4;
        } else {
            fn4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void f() {
    }
}
