package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class cf3 extends jf3 implements Comparable {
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
    public final gf3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public cf3(int r8, defpackage.f9c r9, int r10, defpackage.gf3 r11, int r12, boolean r13, defpackage.af3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf3.<init>(int, f9c, int, gf3, int, boolean, af3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(jf3 jf3Var) {
        int i;
        String str;
        cf3 cf3Var = (cf3) jf3Var;
        mr4 mr4Var = cf3Var.d;
        this.n.getClass();
        mr4 mr4Var2 = this.d;
        int i2 = mr4Var2.N;
        if (i2 != -1 && i2 == mr4Var.N) {
            if ((this.E || ((str = mr4Var2.t) != null && TextUtils.equals(str, mr4Var.t))) && (i = mr4Var2.P) != -1 && i == mr4Var.P && this.N == cf3Var.N && this.O == cf3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(cf3 cf3Var) {
        k08 k08Var;
        k08 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = lf3.l;
            k08Var = a;
        } else {
            k08 k08Var2 = lf3.l;
            k08Var = k08Var2;
            a = k08Var2.a();
        }
        boolean z3 = cf3Var.r;
        int i = cf3Var.L;
        gr2 c = gr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(cf3Var.w);
        dp7 dp7Var = dp7.c;
        gr2 b = c.b(valueOf, valueOf2, dp7Var).a(this.s, cf3Var.s).a(this.x, cf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(cf3Var.y), dp7Var).c(this.I, cf3Var.I).c(this.F, cf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(cf3Var.G), dp7Var).a(this.H, cf3Var.H).c(z2, cf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(cf3Var.M), dp7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), k08Var.a());
        }
        gr2 b2 = b.c(this.N, cf3Var.N).c(this.O, cf3Var.O).c(this.P, cf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(cf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(cf3Var.K), a);
        if (Objects.equals(this.h, cf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
