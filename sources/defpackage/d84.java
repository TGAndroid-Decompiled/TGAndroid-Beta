package defpackage;
public final class d84 implements u1a {
    public final fs4 a;
    public long[] c;
    public boolean d;
    public e84 e;
    public boolean f;
    public int h;
    public final vj2 b = new vj2((byte) 26);
    public long n = -9223372036854775807L;

    public d84(e84 e84Var, fs4 fs4Var, boolean z) {
        this.a = fs4Var;
        this.e = e84Var;
        this.c = e84Var.b;
        c(e84Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void c(e84 e84Var, boolean z) {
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
            int b = gmc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = gmc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int o(long j) {
        int max = Math.max(this.h, gmc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int t(oq4 oq4Var, nc3 nc3Var, int i) {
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
            oq4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void b() {
    }
}
