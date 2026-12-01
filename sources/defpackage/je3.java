package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class je3 extends qe3 implements Comparable {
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
    public final ne3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public je3(int r8, defpackage.w6c r9, int r10, defpackage.ne3 r11, int r12, boolean r13, defpackage.he3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je3.<init>(int, w6c, int, ne3, int, boolean, he3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(qe3 qe3Var) {
        int i;
        String str;
        je3 je3Var = (je3) qe3Var;
        kq4 kq4Var = je3Var.d;
        this.n.getClass();
        kq4 kq4Var2 = this.d;
        int i2 = kq4Var2.N;
        if (i2 != -1 && i2 == kq4Var.N) {
            if ((this.E || ((str = kq4Var2.t) != null && TextUtils.equals(str, kq4Var.t))) && (i = kq4Var2.P) != -1 && i == kq4Var.P && this.N == je3Var.N && this.O == je3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(je3 je3Var) {
        ly7 ly7Var;
        ly7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = se3.l;
            ly7Var = a;
        } else {
            ly7 ly7Var2 = se3.l;
            ly7Var = ly7Var2;
            a = ly7Var2.a();
        }
        boolean z3 = je3Var.r;
        int i = je3Var.L;
        sq2 c = sq2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(je3Var.w);
        co7 co7Var = co7.c;
        sq2 b = c.b(valueOf, valueOf2, co7Var).a(this.s, je3Var.s).a(this.x, je3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(je3Var.y), co7Var).c(this.I, je3Var.I).c(this.F, je3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(je3Var.G), co7Var).a(this.H, je3Var.H).c(z2, je3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(je3Var.M), co7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), ly7Var.a());
        }
        sq2 b2 = b.c(this.N, je3Var.N).c(this.O, je3Var.O).c(this.P, je3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(je3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(je3Var.K), a);
        if (Objects.equals(this.h, je3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
