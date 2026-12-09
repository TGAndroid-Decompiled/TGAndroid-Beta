package defpackage;

import j$.util.Objects;
public final class uf3 extends tf3 {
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
    public final qf3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public uf3(int r7, defpackage.fac r8, int r9, defpackage.qf3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf3.<init>(int, fac, int, qf3, int, java.lang.String, int, boolean):void");
    }

    public static int c(uf3 uf3Var, uf3 uf3Var2) {
        pr2 c = pr2.a.c(uf3Var.n, uf3Var2.n);
        Integer valueOf = Integer.valueOf(uf3Var.y);
        Integer valueOf2 = Integer.valueOf(uf3Var2.y);
        rq7 rq7Var = rq7.c;
        return c.b(valueOf, valueOf2, rq7Var).a(uf3Var.E, uf3Var2.E).a(uf3Var.F, uf3Var2.F).b(Integer.valueOf(uf3Var.G), Integer.valueOf(uf3Var2.G), rq7Var).c(uf3Var.H, uf3Var2.H).a(uf3Var.I, uf3Var2.I).c(uf3Var.r, uf3Var2.r).c(uf3Var.e, uf3Var2.e).c(uf3Var.h, uf3Var2.h).b(Integer.valueOf(uf3Var.x), Integer.valueOf(uf3Var2.x), rq7Var).c(uf3Var.L, uf3Var2.L).c(uf3Var.N, uf3Var2.N).e();
    }

    @Override
    public final int a() {
        return this.K;
    }

    @Override
    public final boolean b(tf3 tf3Var) {
        uf3 uf3Var = (uf3) tf3Var;
        if (this.J || Objects.equals(this.Q, uf3Var.Q)) {
            this.f.getClass();
            if (this.L == uf3Var.L && this.N == uf3Var.N) {
                return true;
            }
            return false;
        }
        return false;
    }
}
