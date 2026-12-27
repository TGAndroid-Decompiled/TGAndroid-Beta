package defpackage;

import android.os.Handler;
public final class bx8 implements z5e {
    public final saa a;
    public final ti4 b = new ti4((byte) 5, false);
    public final ot7 c = new ot7();
    public long d = -9223372036854775807L;
    public final cx8 e;

    public bx8(cx8 cx8Var, t63 t63Var) {
        this.e = cx8Var;
        this.a = new saa(t63Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, y5e y5eVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, y5eVar);
        while (this.a.A(false)) {
            ot7 ot7Var = this.c;
            ot7Var.clear();
            if (this.a.F(this.b, ot7Var, 0, false) == -4) {
                ot7Var.c();
            } else {
                ot7Var = null;
            }
            if (ot7Var != null) {
                long j4 = ot7Var.e;
                mt7 a = this.e.c.a(ot7Var);
                if (a != null) {
                    ac4 ac4Var = (ac4) a.a[0];
                    String str = ac4Var.a;
                    String str2 = ac4Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = ghe.a0(ghe.t(ac4Var.e));
                        } catch (we8 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            ax8 ax8Var = new ax8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, ax8Var));
                        }
                    }
                }
            }
        }
        saa saaVar = this.a;
        naa naaVar = saaVar.a;
        synchronized (saaVar) {
            int i4 = saaVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = saaVar.j(i4);
            }
        }
        naaVar.b(j2);
    }

    @Override
    public final void b(te8 te8Var, int i, int i2) {
        this.a.b(te8Var, i, 0);
    }

    @Override
    public final int c(wb3 wb3Var, int i, boolean z) {
        return this.a.c(wb3Var, i, z);
    }

    @Override
    public final void e(int i, te8 te8Var) {
        b(te8Var, i, 0);
    }

    @Override
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override
    public final void g(cx4 cx4Var) {
        this.a.g(cx4Var);
    }

    @Override
    public final void d(long j) {
    }
}
