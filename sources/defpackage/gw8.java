package defpackage;

import android.os.Handler;
public final class gw8 implements llc {
    public final aaa a;
    public final yi4 b = new yi4((byte) 5, false);
    public final et7 c = new et7();
    public long d = -9223372036854775807L;
    public final hw8 e;

    public gw8(hw8 hw8Var, z63 z63Var) {
        this.e = hw8Var;
        this.a = new aaa(z63Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, klc klcVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, klcVar);
        while (this.a.A(false)) {
            et7 et7Var = this.c;
            et7Var.clear();
            if (this.a.F(this.b, et7Var, 0, false) == -4) {
                et7Var.c();
            } else {
                et7Var = null;
            }
            if (et7Var != null) {
                long j4 = et7Var.e;
                ct7 a = this.e.c.a(et7Var);
                if (a != null) {
                    fc4 fc4Var = (fc4) a.a[0];
                    String str = fc4Var.a;
                    String str2 = fc4Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = swc.a0(swc.t(fc4Var.e));
                        } catch (be8 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            fw8 fw8Var = new fw8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, fw8Var));
                        }
                    }
                }
            }
        }
        aaa aaaVar = this.a;
        v9a v9aVar = aaaVar.a;
        synchronized (aaaVar) {
            int i4 = aaaVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = aaaVar.j(i4);
            }
        }
        v9aVar.b(j2);
    }

    @Override
    public final void b(yd8 yd8Var, int i, int i2) {
        this.a.b(yd8Var, i, 0);
    }

    @Override
    public final int c(cc3 cc3Var, int i, boolean z) {
        return this.a.c(cc3Var, i, z);
    }

    @Override
    public final void e(int i, yd8 yd8Var) {
        b(yd8Var, i, 0);
    }

    @Override
    public final int f(cc3 cc3Var, int i, boolean z) {
        return c(cc3Var, i, z);
    }

    @Override
    public final void g(gx4 gx4Var) {
        this.a.g(gx4Var);
    }

    @Override
    public final void d(long j) {
    }
}
