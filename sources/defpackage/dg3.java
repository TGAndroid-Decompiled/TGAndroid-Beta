package defpackage;

import j$.util.Objects;
public final class dg3 extends cg3 {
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
    public final zf3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public dg3(int r7, defpackage.sec r8, int r9, defpackage.zf3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg3.<init>(int, sec, int, zf3, int, java.lang.String, int, boolean):void");
    }

    public static int c(dg3 dg3Var, dg3 dg3Var2) {
        yr2 c = yr2.a.c(dg3Var.n, dg3Var2.n);
        Integer valueOf = Integer.valueOf(dg3Var.y);
        Integer valueOf2 = Integer.valueOf(dg3Var2.y);
        is7 is7Var = is7.c;
        return c.b(valueOf, valueOf2, is7Var).a(dg3Var.E, dg3Var2.E).a(dg3Var.F, dg3Var2.F).b(Integer.valueOf(dg3Var.G), Integer.valueOf(dg3Var2.G), is7Var).c(dg3Var.H, dg3Var2.H).a(dg3Var.I, dg3Var2.I).c(dg3Var.r, dg3Var2.r).c(dg3Var.e, dg3Var2.e).c(dg3Var.h, dg3Var2.h).b(Integer.valueOf(dg3Var.x), Integer.valueOf(dg3Var2.x), is7Var).c(dg3Var.L, dg3Var2.L).c(dg3Var.N, dg3Var2.N).e();
    }

    @Override
    public final int a() {
        return this.K;
    }

    @Override
    public final boolean b(cg3 cg3Var) {
        dg3 dg3Var = (dg3) cg3Var;
        if (this.J || Objects.equals(this.Q, dg3Var.Q)) {
            this.f.getClass();
            if (this.L == dg3Var.L && this.N == dg3Var.N) {
                return true;
            }
            return false;
        }
        return false;
    }
}
