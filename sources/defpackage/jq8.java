package defpackage;

import android.os.Handler;
public final class jq8 implements e0f {
    public final w2a a;
    public final ey3 b = new ey3((byte) 9, false);
    public final qn7 c = new qn7();
    public long d = -9223372036854775807L;
    public final kq8 e;

    public jq8(kq8 kq8Var, cl2 cl2Var) {
        this.e = kq8Var;
        this.a = new w2a(cl2Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, d0fVar);
        while (this.a.A(false)) {
            qn7 qn7Var = this.c;
            qn7Var.clear();
            if (this.a.F(this.b, qn7Var, 0, false) == -4) {
                qn7Var.c();
            } else {
                qn7Var = null;
            }
            if (qn7Var != null) {
                long j4 = qn7Var.e;
                on7 a = this.e.c.a(qn7Var);
                if (a != null) {
                    m84 m84Var = (m84) a.a[0];
                    String str = m84Var.a;
                    String str2 = m84Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = lbf.a0(lbf.t(m84Var.e));
                        } catch (u88 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            iq8 iq8Var = new iq8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, iq8Var));
                        }
                    }
                }
            }
        }
        w2a w2aVar = this.a;
        r2a r2aVar = w2aVar.a;
        synchronized (w2aVar) {
            int i4 = w2aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = w2aVar.j(i4);
            }
        }
        r2aVar.b(j2);
    }

    @Override
    public final void b(r88 r88Var, int i, int i2) {
        this.a.b(r88Var, i, 0);
    }

    @Override
    public final int c(a93 a93Var, int i, boolean z) {
        return this.a.c(a93Var, i, z);
    }

    @Override
    public final void e(int i, r88 r88Var) {
        b(r88Var, i, 0);
    }

    @Override
    public final int f(a93 a93Var, int i, boolean z) {
        return c(a93Var, i, z);
    }

    @Override
    public final void g(et4 et4Var) {
        this.a.g(et4Var);
    }

    @Override
    public final void d(long j) {
    }
}
