package defpackage;

import j$.util.Objects;
public final class te3 extends se3 {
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
    public final pe3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public te3(int r7, defpackage.u4c r8, int r9, defpackage.pe3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.<init>(int, u4c, int, pe3, int, java.lang.String, int, boolean):void");
    }

    public static int c(te3 te3Var, te3 te3Var2) {
        vq2 c = vq2.a.c(te3Var.n, te3Var2.n);
        Integer valueOf = Integer.valueOf(te3Var.y);
        Integer valueOf2 = Integer.valueOf(te3Var2.y);
        vm7 vm7Var = vm7.c;
        return c.b(valueOf, valueOf2, vm7Var).a(te3Var.E, te3Var2.E).a(te3Var.F, te3Var2.F).b(Integer.valueOf(te3Var.G), Integer.valueOf(te3Var2.G), vm7Var).c(te3Var.H, te3Var2.H).a(te3Var.I, te3Var2.I).c(te3Var.r, te3Var2.r).c(te3Var.e, te3Var2.e).c(te3Var.h, te3Var2.h).b(Integer.valueOf(te3Var.x), Integer.valueOf(te3Var2.x), vm7Var).c(te3Var.L, te3Var2.L).c(te3Var.N, te3Var2.N).e();
    }

    @Override
    public final int a() {
        return this.K;
    }

    @Override
    public final boolean b(se3 se3Var) {
        te3 te3Var = (te3) se3Var;
        if (this.J || Objects.equals(this.Q, te3Var.Q)) {
            this.f.getClass();
            if (this.L == te3Var.L && this.N == te3Var.N) {
                return true;
            }
            return false;
        }
        return false;
    }
}
