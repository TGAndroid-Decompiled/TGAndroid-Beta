package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class df3 extends kf3 implements Comparable {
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
    public final hf3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public df3(int r8, defpackage.r7c r9, int r10, defpackage.hf3 r11, int r12, boolean r13, defpackage.bf3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df3.<init>(int, r7c, int, hf3, int, boolean, bf3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(kf3 kf3Var) {
        int i;
        String str;
        df3 df3Var = (df3) kf3Var;
        er4 er4Var = df3Var.d;
        this.n.getClass();
        er4 er4Var2 = this.d;
        int i2 = er4Var2.N;
        if (i2 != -1 && i2 == er4Var.N) {
            if ((this.E || ((str = er4Var2.t) != null && TextUtils.equals(str, er4Var.t))) && (i = er4Var2.P) != -1 && i == er4Var.P && this.N == df3Var.N && this.O == df3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(df3 df3Var) {
        cz7 cz7Var;
        cz7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = mf3.l;
            cz7Var = a;
        } else {
            cz7 cz7Var2 = mf3.l;
            cz7Var = cz7Var2;
            a = cz7Var2.a();
        }
        boolean z3 = df3Var.r;
        int i = df3Var.L;
        gr2 c = gr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(df3Var.w);
        so7 so7Var = so7.c;
        gr2 b = c.b(valueOf, valueOf2, so7Var).a(this.s, df3Var.s).a(this.x, df3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(df3Var.y), so7Var).c(this.I, df3Var.I).c(this.F, df3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(df3Var.G), so7Var).a(this.H, df3Var.H).c(z2, df3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(df3Var.M), so7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), cz7Var.a());
        }
        gr2 b2 = b.c(this.N, df3Var.N).c(this.O, df3Var.O).c(this.P, df3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(df3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(df3Var.K), a);
        if (Objects.equals(this.h, df3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
