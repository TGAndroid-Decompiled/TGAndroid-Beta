package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class if3 extends pf3 implements Comparable {
    public final boolean E;
    public final boolean F;
    public final int G;
    public final int H;
    public final boolean I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final byte e;
    public final boolean f;
    public final String h;
    public final mf3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public if3(int r8, defpackage.l9c r9, int r10, defpackage.mf3 r11, int r12, boolean r13, defpackage.gf3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if3.<init>(int, l9c, int, mf3, int, boolean, gf3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(pf3 pf3Var) {
        int i;
        String str;
        if3 if3Var = (if3) pf3Var;
        or4 or4Var = if3Var.d;
        this.n.getClass();
        or4 or4Var2 = this.d;
        int i2 = or4Var2.N;
        if (i2 != -1 && i2 == or4Var.N) {
            if ((this.E || ((str = or4Var2.t) != null && TextUtils.equals(str, or4Var.t))) && (i = or4Var2.P) != -1 && i == or4Var.P && this.N == if3Var.N && this.O == if3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(if3 if3Var) {
        r08 r08Var;
        r08 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = rf3.l;
            r08Var = a;
        } else {
            r08 r08Var2 = rf3.l;
            r08Var = r08Var2;
            a = r08Var2.a();
        }
        boolean z3 = if3Var.r;
        int i = if3Var.L;
        kr2 c = kr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(if3Var.w);
        jp7 jp7Var = jp7.c;
        kr2 b = c.b(valueOf, valueOf2, jp7Var).a(this.s, if3Var.s).a(this.x, if3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(if3Var.y), jp7Var).c(this.I, if3Var.I).c(this.F, if3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(if3Var.G), jp7Var).a(this.H, if3Var.H).c(z2, if3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(if3Var.M), jp7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), r08Var.a());
        }
        kr2 b2 = b.c(this.N, if3Var.N).c(this.O, if3Var.O).c(this.P, if3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(if3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(if3Var.K), a);
        if (Objects.equals(this.h, if3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
