package defpackage;

import j$.util.Objects;
public final class ei3 extends di3 {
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
    public final ai3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public ei3(int r7, defpackage.nkc r8, int r9, defpackage.ai3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei3.<init>(int, nkc, int, ai3, int, java.lang.String, int, boolean):void");
    }

    public static int c(ei3 ei3Var, ei3 ei3Var2) {
        ft2 d = ft2.a.d(ei3Var.n, ei3Var2.n);
        Integer valueOf = Integer.valueOf(ei3Var.y);
        Integer valueOf2 = Integer.valueOf(ei3Var2.y);
        jx7 jx7Var = jx7.c;
        return d.c(valueOf, valueOf2, jx7Var).a(ei3Var.H, ei3Var2.H).a(ei3Var.I, ei3Var2.I).c(Integer.valueOf(ei3Var.J), Integer.valueOf(ei3Var2.J), jx7Var).d(ei3Var.K, ei3Var2.K).a(ei3Var.L, ei3Var2.L).d(ei3Var.r, ei3Var2.r).d(ei3Var.e, ei3Var2.e).d(ei3Var.h, ei3Var2.h).c(Integer.valueOf(ei3Var.x), Integer.valueOf(ei3Var2.x), jx7Var).d(ei3Var.O, ei3Var2.O).d(ei3Var.Q, ei3Var2.Q).f();
    }

    @Override
    public final int a() {
        return this.N;
    }

    @Override
    public final boolean b(di3 di3Var) {
        ei3 ei3Var = (ei3) di3Var;
        if (this.M || Objects.equals(this.T, ei3Var.T)) {
            this.f.getClass();
            if (this.O == ei3Var.O && this.Q == ei3Var.Q) {
                return true;
            }
            return false;
        }
        return false;
    }
}
