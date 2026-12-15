package defpackage;

import android.os.Handler;
public final class ap8 implements fcc {
    public final w1a a;
    public final rq4 b = new rq4((byte) 2);
    public final nm7 c = new nm7();
    public long d = -9223372036854775807L;
    public final bp8 e;

    public ap8(bp8 bp8Var, w37 w37Var) {
        this.e = bp8Var;
        this.a = new w1a(w37Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, ecc eccVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, eccVar);
        while (this.a.A(false)) {
            nm7 nm7Var = this.c;
            nm7Var.clear();
            if (this.a.F(this.b, nm7Var, 0, false) == -4) {
                nm7Var.e();
            } else {
                nm7Var = null;
            }
            if (nm7Var != null) {
                long j4 = nm7Var.e;
                lm7 a = this.e.c.a(nm7Var);
                if (a != null) {
                    e84 e84Var = (e84) a.a[0];
                    String str = e84Var.a;
                    String str2 = e84Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = pmc.W(pmc.r(e84Var.e));
                        } catch (w68 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            zo8 zo8Var = new zo8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, zo8Var));
                        }
                    }
                }
            }
        }
        w1a w1aVar = this.a;
        s1a s1aVar = w1aVar.a;
        synchronized (w1aVar) {
            int i4 = w1aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = w1aVar.j(i4);
            }
        }
        s1aVar.b(j2);
    }

    @Override
    public final void b(t68 t68Var, int i, int i2) {
        this.a.b(t68Var, i, 0);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        return this.a.c(u93Var, i, z);
    }

    @Override
    public final void e(int i, t68 t68Var) {
        b(t68Var, i, 0);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        this.a.g(is4Var);
    }

    @Override
    public final void d(long j) {
    }
}
