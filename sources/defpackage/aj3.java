package defpackage;

import j$.util.Objects;
public final class aj3 extends zi3 {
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
    public final wi3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public aj3(int r7, defpackage.v5e r8, int r9, defpackage.wi3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj3.<init>(int, v5e, int, wi3, int, java.lang.String, int, boolean):void");
    }

    public static int c(aj3 aj3Var, aj3 aj3Var2) {
        au2 d = au2.a.d(aj3Var.n, aj3Var2.n);
        Integer valueOf = Integer.valueOf(aj3Var.y);
        Integer valueOf2 = Integer.valueOf(aj3Var2.y);
        ry7 ry7Var = ry7.c;
        return d.c(valueOf, valueOf2, ry7Var).a(aj3Var.H, aj3Var2.H).a(aj3Var.I, aj3Var2.I).c(Integer.valueOf(aj3Var.J), Integer.valueOf(aj3Var2.J), ry7Var).d(aj3Var.K, aj3Var2.K).a(aj3Var.L, aj3Var2.L).d(aj3Var.r, aj3Var2.r).d(aj3Var.e, aj3Var2.e).d(aj3Var.h, aj3Var2.h).c(Integer.valueOf(aj3Var.x), Integer.valueOf(aj3Var2.x), ry7Var).d(aj3Var.O, aj3Var2.O).d(aj3Var.Q, aj3Var2.Q).f();
    }

    @Override
    public final int a() {
        return this.N;
    }

    @Override
    public final boolean b(zi3 zi3Var) {
        aj3 aj3Var = (aj3) zi3Var;
        if (this.M || Objects.equals(this.T, aj3Var.T)) {
            this.f.getClass();
            if (this.O == aj3Var.O && this.Q == aj3Var.Q) {
                return true;
            }
            return false;
        }
        return false;
    }
}
