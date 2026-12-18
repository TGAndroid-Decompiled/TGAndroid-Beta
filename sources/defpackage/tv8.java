package defpackage;

import android.os.Handler;
public final class tv8 implements rkc {
    public final m9a a;
    public final bb4 b = new bb4((byte) 6, false);
    public final gs7 c = new gs7();
    public long d = -9223372036854775807L;
    public final uv8 e;

    public tv8(uv8 uv8Var, re3 re3Var) {
        this.e = uv8Var;
        this.a = new m9a(re3Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, qkcVar);
        while (this.a.A(false)) {
            gs7 gs7Var = this.c;
            gs7Var.clear();
            if (this.a.F(this.b, gs7Var, 0, false) == -4) {
                gs7Var.e();
            } else {
                gs7Var = null;
            }
            if (gs7Var != null) {
                long j4 = gs7Var.e;
                es7 a = this.e.c.a(gs7Var);
                if (a != null) {
                    ab4 ab4Var = (ab4) a.a[0];
                    String str = ab4Var.a;
                    String str2 = ab4Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = ovc.a0(ovc.t(ab4Var.e));
                        } catch (md8 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            sv8 sv8Var = new sv8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, sv8Var));
                        }
                    }
                }
            }
        }
        m9a m9aVar = this.a;
        h9a h9aVar = m9aVar.a;
        synchronized (m9aVar) {
            int i4 = m9aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = m9aVar.j(i4);
            }
        }
        h9aVar.b(j2);
    }

    @Override
    public final void b(jd8 jd8Var, int i, int i2) {
        this.a.b(jd8Var, i, 0);
    }

    @Override
    public final int c(ab3 ab3Var, int i, boolean z) {
        return this.a.c(ab3Var, i, z);
    }

    @Override
    public final void e(int i, jd8 jd8Var) {
        b(jd8Var, i, 0);
    }

    @Override
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override
    public final void g(ew4 ew4Var) {
        this.a.g(ew4Var);
    }

    @Override
    public final void d(long j) {
    }
}
