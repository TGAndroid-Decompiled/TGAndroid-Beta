package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class bj3 extends ij3 implements Comparable {
    public final boolean H;
    public final boolean I;
    public final int J;
    public final int K;
    public final boolean L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public final byte e;
    public final boolean f;
    public final String h;
    public final fj3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public bj3(int r8, defpackage.rmc r9, int r10, defpackage.fj3 r11, int r12, boolean r13, defpackage.zi3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj3.<init>(int, rmc, int, fj3, int, boolean, zi3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(ij3 ij3Var) {
        int i;
        String str;
        bj3 bj3Var = (bj3) ij3Var;
        ix4 ix4Var = bj3Var.d;
        this.n.getClass();
        ix4 ix4Var2 = this.d;
        int i2 = ix4Var2.N;
        if (i2 != -1 && i2 == ix4Var.N) {
            if ((this.H || ((str = ix4Var2.t) != null && TextUtils.equals(str, ix4Var.t))) && (i = ix4Var2.P) != -1 && i == ix4Var.P && this.Q == bj3Var.Q && this.R == bj3Var.R) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(bj3 bj3Var) {
        ua8 ua8Var;
        ua8 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = kj3.l;
            ua8Var = a;
        } else {
            ua8 ua8Var2 = kj3.l;
            ua8Var = ua8Var2;
            a = ua8Var2.a();
        }
        boolean z3 = bj3Var.r;
        int i = bj3Var.O;
        iu2 d = iu2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(bj3Var.w);
        uy7 uy7Var = uy7.c;
        iu2 c = d.c(valueOf, valueOf2, uy7Var).a(this.s, bj3Var.s).a(this.x, bj3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(bj3Var.y), uy7Var).d(this.L, bj3Var.L).d(this.I, bj3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(bj3Var.J), uy7Var).a(this.K, bj3Var.K).d(z2, bj3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(bj3Var.P), uy7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), ua8Var.a());
        }
        iu2 c2 = c.d(this.Q, bj3Var.Q).d(this.R, bj3Var.R).d(this.S, bj3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(bj3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(bj3Var.N), a);
        if (Objects.equals(this.h, bj3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
