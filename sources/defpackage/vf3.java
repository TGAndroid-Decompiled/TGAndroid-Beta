package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class vf3 extends cg3 implements Comparable {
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
    public final zf3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public vf3(int r8, defpackage.sec r9, int r10, defpackage.zf3 r11, int r12, boolean r13, defpackage.tf3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf3.<init>(int, sec, int, zf3, int, boolean, tf3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(cg3 cg3Var) {
        int i;
        String str;
        vf3 vf3Var = (vf3) cg3Var;
        is4 is4Var = vf3Var.d;
        this.n.getClass();
        is4 is4Var2 = this.d;
        int i2 = is4Var2.N;
        if (i2 != -1 && i2 == is4Var.N) {
            if ((this.E || ((str = is4Var2.t) != null && TextUtils.equals(str, is4Var.t))) && (i = is4Var2.P) != -1 && i == is4Var.P && this.N == vf3Var.N && this.O == vf3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(vf3 vf3Var) {
        h48 h48Var;
        h48 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = eg3.l;
            h48Var = a;
        } else {
            h48 h48Var2 = eg3.l;
            h48Var = h48Var2;
            a = h48Var2.a();
        }
        boolean z3 = vf3Var.r;
        int i = vf3Var.L;
        yr2 c = yr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(vf3Var.w);
        is7 is7Var = is7.c;
        yr2 b = c.b(valueOf, valueOf2, is7Var).a(this.s, vf3Var.s).a(this.x, vf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(vf3Var.y), is7Var).c(this.I, vf3Var.I).c(this.F, vf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(vf3Var.G), is7Var).a(this.H, vf3Var.H).c(z2, vf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(vf3Var.M), is7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), h48Var.a());
        }
        yr2 b2 = b.c(this.N, vf3Var.N).c(this.O, vf3Var.O).c(this.P, vf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(vf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(vf3Var.K), a);
        if (Objects.equals(this.h, vf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
