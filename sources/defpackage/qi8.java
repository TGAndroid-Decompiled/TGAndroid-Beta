package defpackage;

import android.os.Handler;
public final class qi8 implements y4c {
    public final rv9 a;
    public final pk4 b = new pk4((byte) 3, false);
    public final ai7 c = new ai7();
    public long d = -9223372036854775807L;
    public final ri8 e;

    public qi8(ri8 ri8Var, oz6 oz6Var) {
        this.e = ri8Var;
        this.a = new rv9(oz6Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, x4c x4cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, x4cVar);
        while (this.a.A(false)) {
            ai7 ai7Var = this.c;
            ai7Var.clear();
            if (this.a.F(this.b, ai7Var, 0, false) == -4) {
                ai7Var.d();
            } else {
                ai7Var = null;
            }
            if (ai7Var != null) {
                long j4 = ai7Var.e;
                yh7 a = this.e.c.a(ai7Var);
                if (a != null) {
                    j64 j64Var = (j64) a.a[0];
                    String str = j64Var.a;
                    String str2 = j64Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = ifc.W(ifc.r(j64Var.e));
                        } catch (q08 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            pi8 pi8Var = new pi8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, pi8Var));
                        }
                    }
                }
            }
        }
        rv9 rv9Var = this.a;
        nv9 nv9Var = rv9Var.a;
        synchronized (rv9Var) {
            int i4 = rv9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = rv9Var.j(i4);
            }
        }
        nv9Var.b(j2);
    }

    @Override
    public final void b(n08 n08Var, int i, int i2) {
        this.a.b(n08Var, i, 0);
    }

    @Override
    public final int c(h83 h83Var, int i, boolean z) {
        return this.a.c(h83Var, i, z);
    }

    @Override
    public final void e(int i, n08 n08Var) {
        b(n08Var, i, 0);
    }

    @Override
    public final int f(h83 h83Var, int i, boolean z) {
        return c(h83Var, i, z);
    }

    @Override
    public final void g(np4 np4Var) {
        this.a.g(np4Var);
    }

    @Override
    public final void d(long j) {
    }
}
