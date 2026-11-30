package defpackage;

import j$.util.Objects;
public final class td3 extends sd3 {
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
    public final pd3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public td3(int r7, defpackage.k4c r8, int r9, defpackage.pd3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td3.<init>(int, k4c, int, pd3, int, java.lang.String, int, boolean):void");
    }

    public static int c(td3 td3Var, td3 td3Var2) {
        yp2 c = yp2.a.c(td3Var.n, td3Var2.n);
        Integer valueOf = Integer.valueOf(td3Var.y);
        Integer valueOf2 = Integer.valueOf(td3Var2.y);
        am7 am7Var = am7.c;
        return c.b(valueOf, valueOf2, am7Var).a(td3Var.E, td3Var2.E).a(td3Var.F, td3Var2.F).b(Integer.valueOf(td3Var.G), Integer.valueOf(td3Var2.G), am7Var).c(td3Var.H, td3Var2.H).a(td3Var.I, td3Var2.I).c(td3Var.r, td3Var2.r).c(td3Var.e, td3Var2.e).c(td3Var.h, td3Var2.h).b(Integer.valueOf(td3Var.x), Integer.valueOf(td3Var2.x), am7Var).c(td3Var.L, td3Var2.L).c(td3Var.N, td3Var2.N).e();
    }

    @Override
    public final int a() {
        return this.K;
    }

    @Override
    public final boolean b(sd3 sd3Var) {
        td3 td3Var = (td3) sd3Var;
        if (this.J || Objects.equals(this.Q, td3Var.Q)) {
            this.f.getClass();
            if (this.L == td3Var.L && this.N == td3Var.N) {
                return true;
            }
            return false;
        }
        return false;
    }
}
