package defpackage;

import android.os.Handler;
public final class pj8 implements v5c {
    public final pw9 a;
    public final ao4 b = new ao4((byte) 1, false);
    public final hi7 c = new hi7();
    public long d = -9223372036854775807L;
    public final qj8 e;

    public pj8(qj8 qj8Var, wz6 wz6Var) {
        this.e = qj8Var;
        this.a = new pw9(wz6Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u5c u5cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, u5cVar);
        while (this.a.A(false)) {
            hi7 hi7Var = this.c;
            hi7Var.clear();
            if (this.a.F(this.b, hi7Var, 0, false) == -4) {
                hi7Var.d();
            } else {
                hi7Var = null;
            }
            if (hi7Var != null) {
                long j4 = hi7Var.e;
                fi7 a = this.e.c.a(hi7Var);
                if (a != null) {
                    q54 q54Var = (q54) a.a[0];
                    String str = q54Var.a;
                    String str2 = q54Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = egc.W(egc.r(q54Var.e));
                        } catch (l18 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            oj8 oj8Var = new oj8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, oj8Var));
                        }
                    }
                }
            }
        }
        pw9 pw9Var = this.a;
        lw9 lw9Var = pw9Var.a;
        synchronized (pw9Var) {
            int i4 = pw9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = pw9Var.j(i4);
            }
        }
        lw9Var.b(j2);
    }

    @Override
    public final void b(i18 i18Var, int i, int i2) {
        this.a.b(i18Var, i, 0);
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        return this.a.c(l73Var, i, z);
    }

    @Override
    public final void e(int i, i18 i18Var) {
        b(i18Var, i, 0);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(np4 np4Var) {
        this.a.g(np4Var);
    }

    @Override
    public final void d(long j) {
    }
}
