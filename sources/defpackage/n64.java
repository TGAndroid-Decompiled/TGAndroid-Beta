package defpackage;
public final class n64 implements ux9 {
    public final jq4 a;
    public long[] c;
    public boolean d;
    public o64 e;
    public boolean f;
    public int h;
    public final ni2 b = new ni2((byte) 27);
    public long n = -9223372036854775807L;

    public n64(o64 o64Var, jq4 jq4Var, boolean z) {
        this.a = jq4Var;
        this.e = o64Var;
        this.c = o64Var.b;
        b(o64Var, z);
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b(o64 o64Var, boolean z) {
        long j;
        int i = this.h;
        long j2 = -9223372036854775807L;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = o64Var;
        long[] jArr = o64Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 != -9223372036854775807L) {
            int b = mhc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = mhc.b(jArr, j, false);
        }
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final int m(long j) {
        int max = Math.max(this.h, mhc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            ya3Var.setFlags(4);
            return -4;
        } else if ((i & 2) == 0 && this.f) {
            if (z) {
                return -3;
            }
            if ((i & 1) == 0) {
                this.h = i2 + 1;
            }
            if ((i & 4) == 0) {
                byte[] p = this.b.p(this.e.a[i2]);
                ya3Var.b(p.length);
                ya3Var.c.put(p);
            }
            ya3Var.e = this.c[i2];
            ya3Var.setFlags(1);
            return -4;
        } else {
            jl4Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void g() {
    }
}
