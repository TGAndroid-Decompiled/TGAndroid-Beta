package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class le3 extends se3 implements Comparable {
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
    public final pe3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public le3(int r8, defpackage.u4c r9, int r10, defpackage.pe3 r11, int r12, boolean r13, defpackage.je3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le3.<init>(int, u4c, int, pe3, int, boolean, je3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(se3 se3Var) {
        int i;
        String str;
        le3 le3Var = (le3) se3Var;
        np4 np4Var = le3Var.d;
        this.n.getClass();
        np4 np4Var2 = this.d;
        int i2 = np4Var2.N;
        if (i2 != -1 && i2 == np4Var.N) {
            if ((this.E || ((str = np4Var2.t) != null && TextUtils.equals(str, np4Var.t))) && (i = np4Var2.P) != -1 && i == np4Var.P && this.N == le3Var.N && this.O == le3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(le3 le3Var) {
        jw7 jw7Var;
        jw7 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = ue3.l;
            jw7Var = a;
        } else {
            jw7 jw7Var2 = ue3.l;
            jw7Var = jw7Var2;
            a = jw7Var2.a();
        }
        boolean z3 = le3Var.r;
        int i = le3Var.L;
        vq2 c = vq2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(le3Var.w);
        vm7 vm7Var = vm7.c;
        vq2 b = c.b(valueOf, valueOf2, vm7Var).a(this.s, le3Var.s).a(this.x, le3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(le3Var.y), vm7Var).c(this.I, le3Var.I).c(this.F, le3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(le3Var.G), vm7Var).a(this.H, le3Var.H).c(z2, le3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(le3Var.M), vm7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), jw7Var.a());
        }
        vq2 b2 = b.c(this.N, le3Var.N).c(this.O, le3Var.O).c(this.P, le3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(le3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(le3Var.K), a);
        if (Objects.equals(this.h, le3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
