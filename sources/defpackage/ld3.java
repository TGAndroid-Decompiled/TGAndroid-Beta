package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class ld3 extends sd3 implements Comparable {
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
    public final pd3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public ld3(int r8, defpackage.k4c r9, int r10, defpackage.pd3 r11, int r12, boolean r13, defpackage.kd3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld3.<init>(int, k4c, int, pd3, int, boolean, kd3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(sd3 sd3Var) {
        int i;
        String str;
        ld3 ld3Var = (ld3) sd3Var;
        ip4 ip4Var = ld3Var.d;
        this.n.getClass();
        ip4 ip4Var2 = this.d;
        int i2 = ip4Var2.N;
        if (i2 != -1 && i2 == ip4Var.N) {
            if ((this.E || ((str = ip4Var2.t) != null && TextUtils.equals(str, ip4Var.t))) && (i = ip4Var2.P) != -1 && i == ip4Var.P && this.N == ld3Var.N && this.O == ld3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(ld3 ld3Var) {
        aw7 aw7Var;
        aw7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = ud3.l;
            aw7Var = a;
        } else {
            aw7 aw7Var2 = ud3.l;
            aw7Var = aw7Var2;
            a = aw7Var2.a();
        }
        boolean z3 = ld3Var.r;
        int i = ld3Var.L;
        yp2 c = yp2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(ld3Var.w);
        am7 am7Var = am7.c;
        yp2 b = c.b(valueOf, valueOf2, am7Var).a(this.s, ld3Var.s).a(this.x, ld3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(ld3Var.y), am7Var).c(this.I, ld3Var.I).c(this.F, ld3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(ld3Var.G), am7Var).a(this.H, ld3Var.H).c(z2, ld3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(ld3Var.M), am7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), aw7Var.a());
        }
        yp2 b2 = b.c(this.N, ld3Var.N).c(this.O, ld3Var.O).c(this.P, ld3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(ld3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(ld3Var.K), a);
        if (Objects.equals(this.h, ld3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
