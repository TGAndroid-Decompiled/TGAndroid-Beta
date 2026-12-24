package defpackage;

import j$.util.Objects;
public final class jj3 extends ij3 {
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
    public final fj3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public jj3(int r7, defpackage.rmc r8, int r9, defpackage.fj3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj3.<init>(int, rmc, int, fj3, int, java.lang.String, int, boolean):void");
    }

    public static int c(jj3 jj3Var, jj3 jj3Var2) {
        iu2 d = iu2.a.d(jj3Var.n, jj3Var2.n);
        Integer valueOf = Integer.valueOf(jj3Var.y);
        Integer valueOf2 = Integer.valueOf(jj3Var2.y);
        uy7 uy7Var = uy7.c;
        return d.c(valueOf, valueOf2, uy7Var).a(jj3Var.H, jj3Var2.H).a(jj3Var.I, jj3Var2.I).c(Integer.valueOf(jj3Var.J), Integer.valueOf(jj3Var2.J), uy7Var).d(jj3Var.K, jj3Var2.K).a(jj3Var.L, jj3Var2.L).d(jj3Var.r, jj3Var2.r).d(jj3Var.e, jj3Var2.e).d(jj3Var.h, jj3Var2.h).c(Integer.valueOf(jj3Var.x), Integer.valueOf(jj3Var2.x), uy7Var).d(jj3Var.O, jj3Var2.O).d(jj3Var.Q, jj3Var2.Q).f();
    }

    @Override
    public final int a() {
        return this.N;
    }

    @Override
    public final boolean b(ij3 ij3Var) {
        jj3 jj3Var = (jj3) ij3Var;
        if (this.M || Objects.equals(this.T, jj3Var.T)) {
            this.f.getClass();
            if (this.O == jj3Var.O && this.Q == jj3Var.Q) {
                return true;
            }
            return false;
        }
        return false;
    }
}
