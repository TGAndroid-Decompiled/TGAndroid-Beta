package defpackage;

import j$.util.Objects;
public final class pe3 extends oe3 {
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
    public final le3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public pe3(int r7, defpackage.i8f r8, int r9, defpackage.le3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe3.<init>(int, i8f, int, le3, int, java.lang.String, int, boolean):void");
    }

    public static int c(pe3 pe3Var, pe3 pe3Var2) {
        wp2 d = wp2.a.d(pe3Var.n, pe3Var2.n);
        Integer valueOf = Integer.valueOf(pe3Var.y);
        Integer valueOf2 = Integer.valueOf(pe3Var2.y);
        ko7 ko7Var = ko7.c;
        return d.c(valueOf, valueOf2, ko7Var).a(pe3Var.H, pe3Var2.H).a(pe3Var.I, pe3Var2.I).c(Integer.valueOf(pe3Var.J), Integer.valueOf(pe3Var2.J), ko7Var).d(pe3Var.K, pe3Var2.K).a(pe3Var.L, pe3Var2.L).d(pe3Var.r, pe3Var2.r).d(pe3Var.e, pe3Var2.e).d(pe3Var.h, pe3Var2.h).c(Integer.valueOf(pe3Var.x), Integer.valueOf(pe3Var2.x), ko7Var).d(pe3Var.O, pe3Var2.O).d(pe3Var.Q, pe3Var2.Q).f();
    }

    @Override
    public final int a() {
        return this.N;
    }

    @Override
    public final boolean b(oe3 oe3Var) {
        pe3 pe3Var = (pe3) oe3Var;
        if (this.M || Objects.equals(this.T, pe3Var.T)) {
            this.f.getClass();
            if (this.O == pe3Var.O && this.Q == pe3Var.Q) {
                return true;
            }
            return false;
        }
        return false;
    }
}
