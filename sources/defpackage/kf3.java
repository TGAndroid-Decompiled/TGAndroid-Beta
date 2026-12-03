package defpackage;

import j$.util.Objects;
public final class kf3 extends jf3 {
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
    public final gf3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public kf3(int r7, defpackage.q7c r8, int r9, defpackage.gf3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf3.<init>(int, q7c, int, gf3, int, java.lang.String, int, boolean):void");
    }

    public static int c(kf3 kf3Var, kf3 kf3Var2) {
        fr2 c = fr2.a.c(kf3Var.n, kf3Var2.n);
        Integer valueOf = Integer.valueOf(kf3Var.y);
        Integer valueOf2 = Integer.valueOf(kf3Var2.y);
        ro7 ro7Var = ro7.c;
        return c.b(valueOf, valueOf2, ro7Var).a(kf3Var.E, kf3Var2.E).a(kf3Var.F, kf3Var2.F).b(Integer.valueOf(kf3Var.G), Integer.valueOf(kf3Var2.G), ro7Var).c(kf3Var.H, kf3Var2.H).a(kf3Var.I, kf3Var2.I).c(kf3Var.r, kf3Var2.r).c(kf3Var.e, kf3Var2.e).c(kf3Var.h, kf3Var2.h).b(Integer.valueOf(kf3Var.x), Integer.valueOf(kf3Var2.x), ro7Var).c(kf3Var.L, kf3Var2.L).c(kf3Var.N, kf3Var2.N).e();
    }

    @Override
    public final int a() {
        return this.K;
    }

    @Override
    public final boolean b(jf3 jf3Var) {
        kf3 kf3Var = (kf3) jf3Var;
        if (this.J || Objects.equals(this.Q, kf3Var.Q)) {
            this.f.getClass();
            if (this.L == kf3Var.L && this.N == kf3Var.N) {
                return true;
            }
            return false;
        }
        return false;
    }
}
