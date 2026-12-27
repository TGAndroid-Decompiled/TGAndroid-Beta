package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class si3 extends zi3 implements Comparable {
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
    public final wi3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public si3(int r8, defpackage.v5e r9, int r10, defpackage.wi3 r11, int r12, boolean r13, defpackage.qi3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si3.<init>(int, v5e, int, wi3, int, boolean, qi3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(zi3 zi3Var) {
        int i;
        String str;
        si3 si3Var = (si3) zi3Var;
        cx4 cx4Var = si3Var.d;
        this.n.getClass();
        cx4 cx4Var2 = this.d;
        int i2 = cx4Var2.N;
        if (i2 != -1 && i2 == cx4Var.N) {
            if ((this.H || ((str = cx4Var2.t) != null && TextUtils.equals(str, cx4Var.t))) && (i = cx4Var2.P) != -1 && i == cx4Var.P && this.Q == si3Var.Q && this.R == si3Var.R) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(si3 si3Var) {
        qa8 qa8Var;
        qa8 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = bj3.l;
            qa8Var = a;
        } else {
            qa8 qa8Var2 = bj3.l;
            qa8Var = qa8Var2;
            a = qa8Var2.a();
        }
        boolean z3 = si3Var.r;
        int i = si3Var.O;
        au2 d = au2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(si3Var.w);
        ry7 ry7Var = ry7.c;
        au2 c = d.c(valueOf, valueOf2, ry7Var).a(this.s, si3Var.s).a(this.x, si3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(si3Var.y), ry7Var).d(this.L, si3Var.L).d(this.I, si3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(si3Var.J), ry7Var).a(this.K, si3Var.K).d(z2, si3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(si3Var.P), ry7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), qa8Var.a());
        }
        au2 c2 = c.d(this.Q, si3Var.Q).d(this.R, si3Var.R).d(this.S, si3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(si3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(si3Var.N), a);
        if (Objects.equals(this.h, si3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
