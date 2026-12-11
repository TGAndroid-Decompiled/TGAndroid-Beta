package defpackage;

import j$.util.Objects;
public final class tf3 extends sf3 {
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
    public final pf3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public tf3(int r7, defpackage.z9c r8, int r9, defpackage.pf3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf3.<init>(int, z9c, int, pf3, int, java.lang.String, int, boolean):void");
    }

    public static int c(tf3 tf3Var, tf3 tf3Var2) {
        or2 c = or2.a.c(tf3Var.n, tf3Var2.n);
        Integer valueOf = Integer.valueOf(tf3Var.y);
        Integer valueOf2 = Integer.valueOf(tf3Var2.y);
        eq7 eq7Var = eq7.c;
        return c.b(valueOf, valueOf2, eq7Var).a(tf3Var.E, tf3Var2.E).a(tf3Var.F, tf3Var2.F).b(Integer.valueOf(tf3Var.G), Integer.valueOf(tf3Var2.G), eq7Var).c(tf3Var.H, tf3Var2.H).a(tf3Var.I, tf3Var2.I).c(tf3Var.r, tf3Var2.r).c(tf3Var.e, tf3Var2.e).c(tf3Var.h, tf3Var2.h).b(Integer.valueOf(tf3Var.x), Integer.valueOf(tf3Var2.x), eq7Var).c(tf3Var.L, tf3Var2.L).c(tf3Var.N, tf3Var2.N).e();
    }

    @Override
    public final int a() {
        return this.K;
    }

    @Override
    public final boolean b(sf3 sf3Var) {
        tf3 tf3Var = (tf3) sf3Var;
        if (this.J || Objects.equals(this.Q, tf3Var.Q)) {
            this.f.getClass();
            if (this.L == tf3Var.L && this.N == tf3Var.N) {
                return true;
            }
            return false;
        }
        return false;
    }
}
