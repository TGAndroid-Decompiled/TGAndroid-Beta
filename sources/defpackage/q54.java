package defpackage;
public final class q54 implements jv9 {
    public final ip4 a;
    public long[] c;
    public boolean d;
    public r54 e;
    public boolean f;
    public int h;
    public final uy6 b = new uy6((byte) 25);
    public long n = -9223372036854775807L;

    public q54(r54 r54Var, ip4 ip4Var, boolean z) {
        this.a = ip4Var;
        this.e = r54Var;
        this.c = r54Var.b;
        b(r54Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b(r54 r54Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = r54Var;
        long[] jArr = r54Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = xec.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = xec.b(jArr, j, false);
        }
    }

    @Override
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            ba3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] t = this.b.t(this.e.a[i2]);
                ba3Var.c(t.length);
                ba3Var.c.put(t);
            }
            ba3Var.e = this.c[i2];
            ba3Var.setFlags(1);
            return -4;
        } else {
            vn4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final int o(long j) {
        int max = Math.max(this.h, xec.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final void g() {
    }
}
