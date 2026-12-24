package defpackage;

import android.os.Handler;
public final class gx8 implements vmc {
    public final aba a;
    public final aj4 b = new aj4((byte) 5, false);
    public final st7 c = new st7();
    public long d = -9223372036854775807L;
    public final hx8 e;

    public gx8(hx8 hx8Var, b73 b73Var) {
        this.e = hx8Var;
        this.a = new aba(b73Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, umcVar);
        while (this.a.A(false)) {
            st7 st7Var = this.c;
            st7Var.clear();
            if (this.a.F(this.b, st7Var, 0, false) == -4) {
                st7Var.c();
            } else {
                st7Var = null;
            }
            if (st7Var != null) {
                long j4 = st7Var.e;
                qt7 a = this.e.c.a(st7Var);
                if (a != null) {
                    hc4 hc4Var = (hc4) a.a[0];
                    String str = hc4Var.a;
                    String str2 = hc4Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = ayc.a0(ayc.t(hc4Var.e));
                        } catch (bf8 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            fx8 fx8Var = new fx8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, fx8Var));
                        }
                    }
                }
            }
        }
        aba abaVar = this.a;
        vaa vaaVar = abaVar.a;
        synchronized (abaVar) {
            int i4 = abaVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = abaVar.j(i4);
            }
        }
        vaaVar.b(j2);
    }

    @Override
    public final void b(ye8 ye8Var, int i, int i2) {
        this.a.b(ye8Var, i, 0);
    }

    @Override
    public final int c(ec3 ec3Var, int i, boolean z) {
        return this.a.c(ec3Var, i, z);
    }

    @Override
    public final void e(int i, ye8 ye8Var) {
        b(ye8Var, i, 0);
    }

    @Override
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override
    public final void g(ix4 ix4Var) {
        this.a.g(ix4Var);
    }

    @Override
    public final void d(long j) {
    }
}
