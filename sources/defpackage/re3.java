package defpackage;

import j$.util.Objects;
public final class re3 extends qe3 {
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
    public final ne3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public re3(int r7, defpackage.w6c r8, int r9, defpackage.ne3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re3.<init>(int, w6c, int, ne3, int, java.lang.String, int, boolean):void");
    }

    public static int c(re3 re3Var, re3 re3Var2) {
        sq2 c = sq2.a.c(re3Var.n, re3Var2.n);
        Integer valueOf = Integer.valueOf(re3Var.y);
        Integer valueOf2 = Integer.valueOf(re3Var2.y);
        co7 co7Var = co7.c;
        return c.b(valueOf, valueOf2, co7Var).a(re3Var.E, re3Var2.E).a(re3Var.F, re3Var2.F).b(Integer.valueOf(re3Var.G), Integer.valueOf(re3Var2.G), co7Var).c(re3Var.H, re3Var2.H).a(re3Var.I, re3Var2.I).c(re3Var.r, re3Var2.r).c(re3Var.e, re3Var2.e).c(re3Var.h, re3Var2.h).b(Integer.valueOf(re3Var.x), Integer.valueOf(re3Var2.x), co7Var).c(re3Var.L, re3Var2.L).c(re3Var.N, re3Var2.N).e();
    }

    @Override
    public final int a() {
        return this.K;
    }

    @Override
    public final boolean b(qe3 qe3Var) {
        re3 re3Var = (re3) qe3Var;
        if (this.J || Objects.equals(this.Q, re3Var.Q)) {
            this.f.getClass();
            if (this.L == re3Var.L && this.N == re3Var.N) {
                return true;
            }
            return false;
        }
        return false;
    }
}
