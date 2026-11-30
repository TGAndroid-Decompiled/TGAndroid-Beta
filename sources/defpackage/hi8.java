package defpackage;

import android.os.Handler;
public final class hi8 implements o4c {
    public final hv9 a;
    public final vn4 b = new vn4((byte) 1, false);
    public final eh7 c = new eh7();
    public long d = -9223372036854775807L;
    public final ii8 e;

    public hi8(ii8 ii8Var, vy6 vy6Var) {
        this.e = ii8Var;
        this.a = new hv9(vy6Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, n4c n4cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, n4cVar);
        while (this.a.A(false)) {
            eh7 eh7Var = this.c;
            eh7Var.clear();
            if (this.a.F(this.b, eh7Var, 0, false) == -4) {
                eh7Var.d();
            } else {
                eh7Var = null;
            }
            if (eh7Var != null) {
                long j4 = eh7Var.e;
                ch7 a = this.e.c.a(eh7Var);
                if (a != null) {
                    o54 o54Var = (o54) a.a[0];
                    String str = o54Var.a;
                    String str2 = o54Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = xec.W(xec.r(o54Var.e));
                        } catch (e08 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            gi8 gi8Var = new gi8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, gi8Var));
                        }
                    }
                }
            }
        }
        hv9 hv9Var = this.a;
        dv9 dv9Var = hv9Var.a;
        synchronized (hv9Var) {
            int i4 = hv9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = hv9Var.j(i4);
            }
        }
        dv9Var.b(j2);
    }

    @Override
    public final void b(b08 b08Var, int i, int i2) {
        this.a.b(b08Var, i, 0);
    }

    @Override
    public final int c(i73 i73Var, int i, boolean z) {
        return this.a.c(i73Var, i, z);
    }

    @Override
    public final void e(int i, b08 b08Var) {
        b(b08Var, i, 0);
    }

    @Override
    public final int f(i73 i73Var, int i, boolean z) {
        return c(i73Var, i, z);
    }

    @Override
    public final void g(ip4 ip4Var) {
        this.a.g(ip4Var);
    }

    @Override
    public final void d(long j) {
    }
}
