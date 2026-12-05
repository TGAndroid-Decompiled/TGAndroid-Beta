package defpackage;

import android.os.Handler;
public final class sm8 implements j9c {
    public final pz9 a;
    public final nm4 b = new nm4((byte) 3, false);
    public final nk7 c = new nk7();
    public long d = -9223372036854775807L;
    public final tm8 e;

    public sm8(tm8 tm8Var, z17 z17Var) {
        this.e = tm8Var;
        this.a = new pz9(z17Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, i9cVar);
        while (this.a.A(false)) {
            nk7 nk7Var = this.c;
            nk7Var.clear();
            if (this.a.F(this.b, nk7Var, 0, false) == -4) {
                nk7Var.c();
            } else {
                nk7Var = null;
            }
            if (nk7Var != null) {
                long j4 = nk7Var.e;
                lk7 a = this.e.c.a(nk7Var);
                if (a != null) {
                    g74 g74Var = (g74) a.a[0];
                    String str = g74Var.a;
                    String str2 = g74Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = wjc.W(wjc.r(g74Var.e));
                        } catch (o48 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            rm8 rm8Var = new rm8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, rm8Var));
                        }
                    }
                }
            }
        }
        pz9 pz9Var = this.a;
        lz9 lz9Var = pz9Var.a;
        synchronized (pz9Var) {
            int i4 = pz9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = pz9Var.j(i4);
            }
        }
        lz9Var.b(j2);
    }

    @Override
    public final void b(l48 l48Var, int i, int i2) {
        this.a.b(l48Var, i, 0);
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        return this.a.c(y83Var, i, z);
    }

    @Override
    public final void e(int i, l48 l48Var) {
        b(l48Var, i, 0);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(mr4 mr4Var) {
        this.a.g(mr4Var);
    }

    @Override
    public final void d(long j) {
    }
}
