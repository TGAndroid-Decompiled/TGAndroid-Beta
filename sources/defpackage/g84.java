package defpackage;
public final class g84 implements y1a {
    public final is4 a;
    public long[] c;
    public boolean d;
    public h84 e;
    public boolean f;
    public int h;
    public final vj2 b = new vj2((byte) 26);
    public long n = -9223372036854775807L;

    public g84(h84 h84Var, is4 is4Var, boolean z) {
        this.a = is4Var;
        this.e = h84Var;
        this.c = h84Var.b;
        c(h84Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void c(h84 h84Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = h84Var;
        long[] jArr = h84Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = pmc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = pmc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int o(long j) {
        int max = Math.max(this.h, pmc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            nc3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] o = this.b.o(this.e.a[i2]);
                nc3Var.c(o.length);
                nc3Var.c.put(o);
            }
            nc3Var.e = this.c[i2];
            nc3Var.setFlags(1);
            return -4;
        } else {
            rq4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void b() {
    }
}
