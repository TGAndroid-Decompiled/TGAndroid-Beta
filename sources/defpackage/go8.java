package defpackage;

import android.os.Handler;
public final class go8 implements jac {
    public final v0a a;
    public final dq4 b = new dq4((byte) 2);
    public final zl7 c = new zl7();
    public long d = -9223372036854775807L;
    public final ho8 e;

    public go8(ho8 ho8Var, j37 j37Var) {
        this.e = ho8Var;
        this.a = new v0a(j37Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, iac iacVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, iacVar);
        while (this.a.A(false)) {
            zl7 zl7Var = this.c;
            zl7Var.clear();
            if (this.a.F(this.b, zl7Var, 0, false) == -4) {
                zl7Var.c();
            } else {
                zl7Var = null;
            }
            if (zl7Var != null) {
                long j4 = zl7Var.e;
                xl7 a = this.e.c.a(zl7Var);
                if (a != null) {
                    o74 o74Var = (o74) a.a[0];
                    String str = o74Var.a;
                    String str2 = o74Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = wkc.W(wkc.r(o74Var.e));
                        } catch (c68 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            fo8 fo8Var = new fo8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, fo8Var));
                        }
                    }
                }
            }
        }
        v0a v0aVar = this.a;
        r0a r0aVar = v0aVar.a;
        synchronized (v0aVar) {
            int i4 = v0aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = v0aVar.j(i4);
            }
        }
        r0aVar.b(j2);
    }

    @Override
    public final void b(z58 z58Var, int i, int i2) {
        this.a.b(z58Var, i, 0);
    }

    @Override
    public final int c(i93 i93Var, int i, boolean z) {
        return this.a.c(i93Var, i, z);
    }

    @Override
    public final void e(int i, z58 z58Var) {
        b(z58Var, i, 0);
    }

    @Override
    public final int f(i93 i93Var, int i, boolean z) {
        return c(i93Var, i, z);
    }

    @Override
    public final void g(ur4 ur4Var) {
        this.a.g(ur4Var);
    }

    @Override
    public final void d(long j) {
    }
}
