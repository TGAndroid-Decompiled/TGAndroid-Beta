package defpackage;

import j$.util.Objects;
public final class hj3 extends gj3 {
    public final int H;
    public final int I;
    public final int J;
    public final boolean K;
    public final int L;
    public final boolean M;
    public final byte N;
    public final boolean O;
    public final boolean P;
    public final boolean Q;
    public final byte R;
    public final boolean S;
    public final String T;
    public final boolean e;
    public final dj3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public hj3(int r7, defpackage.hlc r8, int r9, defpackage.dj3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj3.<init>(int, hlc, int, dj3, int, java.lang.String, int, boolean):void");
    }

    public static int c(hj3 hj3Var, hj3 hj3Var2) {
        gu2 d = gu2.a.d(hj3Var.n, hj3Var2.n);
        Integer valueOf = Integer.valueOf(hj3Var.y);
        Integer valueOf2 = Integer.valueOf(hj3Var2.y);
        gy7 gy7Var = gy7.c;
        return d.c(valueOf, valueOf2, gy7Var).a(hj3Var.H, hj3Var2.H).a(hj3Var.I, hj3Var2.I).c(Integer.valueOf(hj3Var.J), Integer.valueOf(hj3Var2.J), gy7Var).d(hj3Var.K, hj3Var2.K).a(hj3Var.L, hj3Var2.L).d(hj3Var.r, hj3Var2.r).d(hj3Var.e, hj3Var2.e).d(hj3Var.h, hj3Var2.h).c(Integer.valueOf(hj3Var.x), Integer.valueOf(hj3Var2.x), gy7Var).d(hj3Var.O, hj3Var2.O).d(hj3Var.Q, hj3Var2.Q).f();
    }

    @Override
    public final int a() {
        return this.N;
    }

    @Override
    public final boolean b(gj3 gj3Var) {
        hj3 hj3Var = (hj3) gj3Var;
        if (this.M || Objects.equals(this.T, hj3Var.T)) {
            this.f.getClass();
            if (this.O == hj3Var.O && this.Q == hj3Var.Q) {
                return true;
            }
            return false;
        }
        return false;
    }
}
