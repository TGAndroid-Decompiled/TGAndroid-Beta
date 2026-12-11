package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class lf3 extends sf3 implements Comparable {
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
    public final pf3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public lf3(int r8, defpackage.z9c r9, int r10, defpackage.pf3 r11, int r12, boolean r13, defpackage.jf3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf3.<init>(int, z9c, int, pf3, int, boolean, jf3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(sf3 sf3Var) {
        int i;
        String str;
        lf3 lf3Var = (lf3) sf3Var;
        sr4 sr4Var = lf3Var.d;
        this.n.getClass();
        sr4 sr4Var2 = this.d;
        int i2 = sr4Var2.N;
        if (i2 != -1 && i2 == sr4Var.N) {
            if ((this.E || ((str = sr4Var2.t) != null && TextUtils.equals(str, sr4Var.t))) && (i = sr4Var2.P) != -1 && i == sr4Var.P && this.N == lf3Var.N && this.O == lf3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(lf3 lf3Var) {
        l18 l18Var;
        l18 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = uf3.l;
            l18Var = a;
        } else {
            l18 l18Var2 = uf3.l;
            l18Var = l18Var2;
            a = l18Var2.a();
        }
        boolean z3 = lf3Var.r;
        int i = lf3Var.L;
        or2 c = or2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(lf3Var.w);
        eq7 eq7Var = eq7.c;
        or2 b = c.b(valueOf, valueOf2, eq7Var).a(this.s, lf3Var.s).a(this.x, lf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(lf3Var.y), eq7Var).c(this.I, lf3Var.I).c(this.F, lf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(lf3Var.G), eq7Var).a(this.H, lf3Var.H).c(z2, lf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(lf3Var.M), eq7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), l18Var.a());
        }
        or2 b2 = b.c(this.N, lf3Var.N).c(this.O, lf3Var.O).c(this.P, lf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(lf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(lf3Var.K), a);
        if (Objects.equals(this.h, lf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
