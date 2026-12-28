package defpackage;

import android.os.Handler;
public final class ro8 implements axe {
    public final d1a a;
    public final dy3 b = new dy3((byte) 9, false);
    public final lm7 c = new lm7();
    public long d = -9223372036854775807L;
    public final so8 e;

    public ro8(so8 so8Var, bl2 bl2Var) {
        this.e = so8Var;
        this.a = new d1a(bl2Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, zweVar);
        while (this.a.A(false)) {
            lm7 lm7Var = this.c;
            lm7Var.clear();
            if (this.a.F(this.b, lm7Var, 0, false) == -4) {
                lm7Var.c();
            } else {
                lm7Var = null;
            }
            if (lm7Var != null) {
                long j4 = lm7Var.e;
                jm7 a = this.e.c.a(lm7Var);
                if (a != null) {
                    l84 l84Var = (l84) a.a[0];
                    String str = l84Var.a;
                    String str2 = l84Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = t7f.a0(t7f.t(l84Var.e));
                        } catch (c78 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            qo8 qo8Var = new qo8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, qo8Var));
                        }
                    }
                }
            }
        }
        d1a d1aVar = this.a;
        y0a y0aVar = d1aVar.a;
        synchronized (d1aVar) {
            int i4 = d1aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = d1aVar.j(i4);
            }
        }
        y0aVar.b(j2);
    }

    @Override
    public final void b(z68 z68Var, int i, int i2) {
        this.a.b(z68Var, i, 0);
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        return this.a.c(z83Var, i, z);
    }

    @Override
    public final void e(int i, z68 z68Var) {
        b(z68Var, i, 0);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void g(dt4 dt4Var) {
        this.a.g(dt4Var);
    }

    @Override
    public final void d(long j) {
    }
}
