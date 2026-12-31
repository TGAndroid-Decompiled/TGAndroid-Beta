package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class he3 extends oe3 implements Comparable {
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
    public final le3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public he3(int r8, defpackage.i8f r9, int r10, defpackage.le3 r11, int r12, boolean r13, defpackage.fe3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he3.<init>(int, i8f, int, le3, int, boolean, fe3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(oe3 oe3Var) {
        int i;
        String str;
        he3 he3Var = (he3) oe3Var;
        qq4 qq4Var = he3Var.d;
        this.n.getClass();
        qq4 qq4Var2 = this.d;
        int i2 = qq4Var2.N;
        if (i2 != -1 && i2 == qq4Var.N) {
            if ((this.H || ((str = qq4Var2.t) != null && TextUtils.equals(str, qq4Var.t))) && (i = qq4Var2.P) != -1 && i == qq4Var.P && this.Q == he3Var.Q && this.R == he3Var.R) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(he3 he3Var) {
        g08 g08Var;
        g08 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = qe3.l;
            g08Var = a;
        } else {
            g08 g08Var2 = qe3.l;
            g08Var = g08Var2;
            a = g08Var2.a();
        }
        boolean z3 = he3Var.r;
        int i = he3Var.O;
        wp2 d = wp2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(he3Var.w);
        ko7 ko7Var = ko7.c;
        wp2 c = d.c(valueOf, valueOf2, ko7Var).a(this.s, he3Var.s).a(this.x, he3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(he3Var.y), ko7Var).d(this.L, he3Var.L).d(this.I, he3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(he3Var.J), ko7Var).a(this.K, he3Var.K).d(z2, he3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(he3Var.P), ko7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), g08Var.a());
        }
        wp2 c2 = c.d(this.Q, he3Var.Q).d(this.R, he3Var.R).d(this.S, he3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(he3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(he3Var.N), a);
        if (Objects.equals(this.h, he3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
