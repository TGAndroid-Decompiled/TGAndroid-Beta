package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class mf3 extends tf3 implements Comparable {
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
    public final qf3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public mf3(int r8, defpackage.fac r9, int r10, defpackage.qf3 r11, int r12, boolean r13, defpackage.lf3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mf3.<init>(int, fac, int, qf3, int, boolean, lf3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(tf3 tf3Var) {
        int i;
        String str;
        mf3 mf3Var = (mf3) tf3Var;
        ur4 ur4Var = mf3Var.d;
        this.n.getClass();
        ur4 ur4Var2 = this.d;
        int i2 = ur4Var2.N;
        if (i2 != -1 && i2 == ur4Var.N) {
            if ((this.E || ((str = ur4Var2.t) != null && TextUtils.equals(str, ur4Var.t))) && (i = ur4Var2.P) != -1 && i == ur4Var.P && this.N == mf3Var.N && this.O == mf3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(mf3 mf3Var) {
        w18 w18Var;
        w18 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = vf3.l;
            w18Var = a;
        } else {
            w18 w18Var2 = vf3.l;
            w18Var = w18Var2;
            a = w18Var2.a();
        }
        boolean z3 = mf3Var.r;
        int i = mf3Var.L;
        pr2 c = pr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(mf3Var.w);
        rq7 rq7Var = rq7.c;
        pr2 b = c.b(valueOf, valueOf2, rq7Var).a(this.s, mf3Var.s).a(this.x, mf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(mf3Var.y), rq7Var).c(this.I, mf3Var.I).c(this.F, mf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(mf3Var.G), rq7Var).a(this.H, mf3Var.H).c(z2, mf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(mf3Var.M), rq7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), w18Var.a());
        }
        pr2 b2 = b.c(this.N, mf3Var.N).c(this.O, mf3Var.O).c(this.P, mf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(mf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(mf3Var.K), a);
        if (Objects.equals(this.h, mf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
