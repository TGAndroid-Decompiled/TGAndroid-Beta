package defpackage;

import j$.util.Objects;
public final class fg3 extends eg3 {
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
    public final bg3 f;
    public final boolean h;
    public final boolean n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public fg3(int r7, defpackage.wwe r8, int r9, defpackage.bg3 r10, int r11, java.lang.String r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg3.<init>(int, wwe, int, bg3, int, java.lang.String, int, boolean):void");
    }

    public static int c(fg3 fg3Var, fg3 fg3Var2) {
        lr2 d = lr2.a.d(fg3Var.n, fg3Var2.n);
        Integer valueOf = Integer.valueOf(fg3Var.y);
        Integer valueOf2 = Integer.valueOf(fg3Var2.y);
        lr7 lr7Var = lr7.c;
        return d.c(valueOf, valueOf2, lr7Var).a(fg3Var.H, fg3Var2.H).a(fg3Var.I, fg3Var2.I).c(Integer.valueOf(fg3Var.J), Integer.valueOf(fg3Var2.J), lr7Var).d(fg3Var.K, fg3Var2.K).a(fg3Var.L, fg3Var2.L).d(fg3Var.r, fg3Var2.r).d(fg3Var.e, fg3Var2.e).d(fg3Var.h, fg3Var2.h).c(Integer.valueOf(fg3Var.x), Integer.valueOf(fg3Var2.x), lr7Var).d(fg3Var.O, fg3Var2.O).d(fg3Var.Q, fg3Var2.Q).f();
    }

    @Override
    public final int a() {
        return this.N;
    }

    @Override
    public final boolean b(eg3 eg3Var) {
        fg3 fg3Var = (fg3) eg3Var;
        if (this.M || Objects.equals(this.T, fg3Var.T)) {
            this.f.getClass();
            if (this.O == fg3Var.O && this.Q == fg3Var.Q) {
                return true;
            }
            return false;
        }
        return false;
    }
}
