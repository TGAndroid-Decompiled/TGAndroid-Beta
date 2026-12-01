package defpackage;

import android.os.Handler;
public final class tk8 implements a7c {
    public final rx9 a;
    public final jl4 b = new jl4((byte) 3, false);
    public final ij7 c = new ij7();
    public long d = -9223372036854775807L;
    public final uk8 e;

    public tk8(uk8 uk8Var, v07 v07Var) {
        this.e = uk8Var;
        this.a = new rx9(v07Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, z6c z6cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, z6cVar);
        while (this.a.A(false)) {
            ij7 ij7Var = this.c;
            ij7Var.clear();
            if (this.a.F(this.b, ij7Var, 0, false) == -4) {
                ij7Var.c();
            } else {
                ij7Var = null;
            }
            if (ij7Var != null) {
                long j4 = ij7Var.e;
                gj7 a = this.e.c.a(ij7Var);
                if (a != null) {
                    m64 m64Var = (m64) a.a[0];
                    String str = m64Var.a;
                    String str2 = m64Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = jhc.W(jhc.r(m64Var.e));
                        } catch (p28 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            sk8 sk8Var = new sk8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, sk8Var));
                        }
                    }
                }
            }
        }
        rx9 rx9Var = this.a;
        nx9 nx9Var = rx9Var.a;
        synchronized (rx9Var) {
            int i4 = rx9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = rx9Var.j(i4);
            }
        }
        nx9Var.b(j2);
    }

    @Override
    public final void b(m28 m28Var, int i, int i2) {
        this.a.b(m28Var, i, 0);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        return this.a.c(f83Var, i, z);
    }

    @Override
    public final void e(int i, m28 m28Var) {
        b(m28Var, i, 0);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(kq4 kq4Var) {
        this.a.g(kq4Var);
    }

    @Override
    public final void d(long j) {
    }
}
