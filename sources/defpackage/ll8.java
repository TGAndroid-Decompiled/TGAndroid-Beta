package defpackage;

import android.os.Handler;
public final class ll8 implements v7c {
    public final iy9 a;
    public final em4 b = new em4((byte) 3, false);
    public final ck7 c = new ck7();
    public long d = -9223372036854775807L;
    public final ml8 e;

    public ll8(ml8 ml8Var, p17 p17Var) {
        this.e = ml8Var;
        this.a = new iy9(p17Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, u7cVar);
        while (this.a.A(false)) {
            ck7 ck7Var = this.c;
            ck7Var.clear();
            if (this.a.F(this.b, ck7Var, 0, false) == -4) {
                ck7Var.e();
            } else {
                ck7Var = null;
            }
            if (ck7Var != null) {
                long j4 = ck7Var.e;
                ak7 a = this.e.c.a(ck7Var);
                if (a != null) {
                    h74 h74Var = (h74) a.a[0];
                    String str = h74Var.a;
                    String str2 = h74Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = hic.W(hic.r(h74Var.e));
                        } catch (g38 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            kl8 kl8Var = new kl8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, kl8Var));
                        }
                    }
                }
            }
        }
        iy9 iy9Var = this.a;
        ey9 ey9Var = iy9Var.a;
        synchronized (iy9Var) {
            int i4 = iy9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = iy9Var.j(i4);
            }
        }
        ey9Var.b(j2);
    }

    @Override
    public final void b(d38 d38Var, int i, int i2) {
        this.a.b(d38Var, i, 0);
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        return this.a.c(z83Var, i, z);
    }

    @Override
    public final void e(int i, d38 d38Var) {
        b(d38Var, i, 0);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void g(er4 er4Var) {
        this.a.g(er4Var);
    }

    @Override
    public final void d(long j) {
    }
}
