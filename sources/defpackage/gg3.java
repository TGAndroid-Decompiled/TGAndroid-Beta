package defpackage;

import j$.util.Objects;
public final class gg3 extends fg3 {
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
    public final cg3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public gg3(int r7, defpackage.a0f r8, int r9, defpackage.cg3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg3.<init>(int, a0f, int, cg3, int, java.lang.String, int, boolean):void");
    }

    public static int c(gg3 gg3Var, gg3 gg3Var2) {
        mr2 d = mr2.a.d(gg3Var.n, gg3Var2.n);
        Integer valueOf = Integer.valueOf(gg3Var.y);
        Integer valueOf2 = Integer.valueOf(gg3Var2.y);
        qs7 qs7Var = qs7.c;
        return d.c(valueOf, valueOf2, qs7Var).a(gg3Var.H, gg3Var2.H).a(gg3Var.I, gg3Var2.I).c(Integer.valueOf(gg3Var.J), Integer.valueOf(gg3Var2.J), qs7Var).d(gg3Var.K, gg3Var2.K).a(gg3Var.L, gg3Var2.L).d(gg3Var.r, gg3Var2.r).d(gg3Var.e, gg3Var2.e).d(gg3Var.h, gg3Var2.h).c(Integer.valueOf(gg3Var.x), Integer.valueOf(gg3Var2.x), qs7Var).d(gg3Var.O, gg3Var2.O).d(gg3Var.Q, gg3Var2.Q).f();
    }

    @Override
    public final int a() {
        return this.N;
    }

    @Override
    public final boolean b(fg3 fg3Var) {
        gg3 gg3Var = (gg3) fg3Var;
        if (this.M || Objects.equals(this.T, gg3Var.T)) {
            this.f.getClass();
            if (this.O == gg3Var.O && this.Q == gg3Var.Q) {
                return true;
            }
            return false;
        }
        return false;
    }
}
