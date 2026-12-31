package defpackage;

import android.os.Handler;
public final class pl8 implements m8f {
    public final yw9 a;
    public final oj3 b = new oj3((byte) 11, false);
    public final kj7 c = new kj7();
    public long d = -9223372036854775807L;
    public final ql8 e;

    public pl8(ql8 ql8Var, oh2 oh2Var) {
        this.e = ql8Var;
        this.a = new yw9(oh2Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, l8f l8fVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, l8fVar);
        while (this.a.A(false)) {
            kj7 kj7Var = this.c;
            kj7Var.clear();
            if (this.a.F(this.b, kj7Var, 0, false) == -4) {
                kj7Var.c();
            } else {
                kj7Var = null;
            }
            if (kj7Var != null) {
                long j4 = kj7Var.e;
                ij7 a = this.e.c.a(kj7Var);
                if (a != null) {
                    l64 l64Var = (l64) a.a[0];
                    String str = l64Var.a;
                    String str2 = l64Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = pjf.a0(pjf.t(l64Var.e));
                        } catch (k48 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            ol8 ol8Var = new ol8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, ol8Var));
                        }
                    }
                }
            }
        }
        yw9 yw9Var = this.a;
        tw9 tw9Var = yw9Var.a;
        synchronized (yw9Var) {
            int i4 = yw9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = yw9Var.j(i4);
            }
        }
        tw9Var.b(j2);
    }

    @Override
    public final void b(h48 h48Var, int i, int i2) {
        this.a.b(h48Var, i, 0);
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        return this.a.c(l73Var, i, z);
    }

    @Override
    public final void e(int i, h48 h48Var) {
        b(h48Var, i, 0);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(qq4 qq4Var) {
        this.a.g(qq4Var);
    }

    @Override
    public final void d(long j) {
    }
}
