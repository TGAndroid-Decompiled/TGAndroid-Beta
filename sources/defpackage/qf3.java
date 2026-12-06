package defpackage;

import j$.util.Objects;
public final class qf3 extends pf3 {
    public final int E;
    public final int F;
    public final int G;
    public final boolean H;
    public final int I;
    public final boolean J;
    public final byte K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final byte O;
    public final boolean P;
    public final String Q;
    public final boolean e;
    public final mf3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public qf3(int r7, defpackage.l9c r8, int r9, defpackage.mf3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf3.<init>(int, l9c, int, mf3, int, java.lang.String, int, boolean):void");
    }

    public static int c(qf3 qf3Var, qf3 qf3Var2) {
        kr2 c = kr2.a.c(qf3Var.n, qf3Var2.n);
        Integer valueOf = Integer.valueOf(qf3Var.y);
        Integer valueOf2 = Integer.valueOf(qf3Var2.y);
        jp7 jp7Var = jp7.c;
        return c.b(valueOf, valueOf2, jp7Var).a(qf3Var.E, qf3Var2.E).a(qf3Var.F, qf3Var2.F).b(Integer.valueOf(qf3Var.G), Integer.valueOf(qf3Var2.G), jp7Var).c(qf3Var.H, qf3Var2.H).a(qf3Var.I, qf3Var2.I).c(qf3Var.r, qf3Var2.r).c(qf3Var.e, qf3Var2.e).c(qf3Var.h, qf3Var2.h).b(Integer.valueOf(qf3Var.x), Integer.valueOf(qf3Var2.x), jp7Var).c(qf3Var.L, qf3Var2.L).c(qf3Var.N, qf3Var2.N).e();
    }

    @Override
    public final int a() {
        return this.K;
    }

    @Override
    public final boolean b(pf3 pf3Var) {
        qf3 qf3Var = (qf3) pf3Var;
        if (this.J || Objects.equals(this.Q, qf3Var.Q)) {
            this.f.getClass();
            if (this.L == qf3Var.L && this.N == qf3Var.N) {
                return true;
            }
            return false;
        }
        return false;
    }
}
