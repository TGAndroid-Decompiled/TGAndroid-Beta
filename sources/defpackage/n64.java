package defpackage;
public final class n64 implements ax9 {
    public final qq4 a;
    public long[] c;
    public boolean d;
    public o64 e;
    public boolean f;
    public int h;
    public final oj3 b = new oj3((byte) 5);
    public long n = -9223372036854775807L;

    public n64(o64 o64Var, qq4 qq4Var, boolean z) {
        this.a = qq4Var;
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
            int b = pjf.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j2 = j3;
            }
            this.n = j2;
        } else if (j != -9223372036854775807L) {
            this.h = pjf.b(jArr, j, false);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int n(long j) {
        int max = Math.max(this.h, pjf.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        boolean z;
        int i2 = this.h;
        if (i2 == this.c.length) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d) {
            ia3Var.setFlags(4);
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
                ia3Var.b(k.length);
                ia3Var.c.put(k);
            }
            ia3Var.e = this.c[i2];
            ia3Var.setFlags(1);
            return -4;
        } else {
            oj3Var.c = this.a;
            this.f = true;
            return -5;
        }
    }

    @Override
    public final void c() {
    }
}
