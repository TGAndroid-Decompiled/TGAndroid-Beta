package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class od3 extends vd3 implements Comparable {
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
    public final sd3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public od3(int r8, defpackage.r5c r9, int r10, defpackage.sd3 r11, int r12, boolean r13, defpackage.nd3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od3.<init>(int, r5c, int, sd3, int, boolean, nd3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(vd3 vd3Var) {
        int i;
        String str;
        od3 od3Var = (od3) vd3Var;
        np4 np4Var = od3Var.d;
        this.n.getClass();
        np4 np4Var2 = this.d;
        int i2 = np4Var2.N;
        if (i2 != -1 && i2 == np4Var.N) {
            if ((this.E || ((str = np4Var2.t) != null && TextUtils.equals(str, np4Var.t))) && (i = np4Var2.P) != -1 && i == np4Var.P && this.N == od3Var.N && this.O == od3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(od3 od3Var) {
        hx7 hx7Var;
        hx7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = xd3.l;
            hx7Var = a;
        } else {
            hx7 hx7Var2 = xd3.l;
            hx7Var = hx7Var2;
            a = hx7Var2.a();
        }
        boolean z3 = od3Var.r;
        int i = od3Var.L;
        zp2 c = zp2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(od3Var.w);
        cn7 cn7Var = cn7.c;
        zp2 b = c.b(valueOf, valueOf2, cn7Var).a(this.s, od3Var.s).a(this.x, od3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(od3Var.y), cn7Var).c(this.I, od3Var.I).c(this.F, od3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(od3Var.G), cn7Var).a(this.H, od3Var.H).c(z2, od3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(od3Var.M), cn7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), hx7Var.a());
        }
        zp2 b2 = b.c(this.N, od3Var.N).c(this.O, od3Var.O).c(this.P, od3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(od3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(od3Var.K), a);
        if (Objects.equals(this.h, od3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
