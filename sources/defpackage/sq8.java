package defpackage;

import android.os.Handler;
public final class sq8 implements wec {
    public final r3a a;
    public final fn4 b = new fn4((byte) 3, false);
    public final rn7 c = new rn7();
    public long d = -9223372036854775807L;
    public final tq8 e;

    public sq8(tq8 tq8Var, ue3 ue3Var) {
        this.e = tq8Var;
        this.a = new r3a(ue3Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, vec vecVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, vecVar);
        while (this.a.A(false)) {
            rn7 rn7Var = this.c;
            rn7Var.clear();
            if (this.a.F(this.b, rn7Var, 0, false) == -4) {
                rn7Var.d();
            } else {
                rn7Var = null;
            }
            if (rn7Var != null) {
                long j4 = rn7Var.e;
                pn7 a = this.e.c.a(rn7Var);
                if (a != null) {
                    b84 b84Var = (b84) a.a[0];
                    String str = b84Var.a;
                    String str2 = b84Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = spc.W(spc.r(b84Var.e));
                        } catch (p88 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            rq8 rq8Var = new rq8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, rq8Var));
                        }
                    }
                }
            }
        }
        r3a r3aVar = this.a;
        n3a n3aVar = r3aVar.a;
        synchronized (r3aVar) {
            int i4 = r3aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = r3aVar.j(i4);
            }
        }
        n3aVar.b(j2);
    }

    @Override
    public final void b(m88 m88Var, int i, int i2) {
        this.a.b(m88Var, i, 0);
    }

    @Override
    public final int c(p93 p93Var, int i, boolean z) {
        return this.a.c(p93Var, i, z);
    }

    @Override
    public final void e(int i, m88 m88Var) {
        b(m88Var, i, 0);
    }

    @Override
    public final int f(p93 p93Var, int i, boolean z) {
        return c(p93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        this.a.g(is4Var);
    }

    @Override
    public final void d(long j) {
    }
}
