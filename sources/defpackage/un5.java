package defpackage;

import java.util.List;
import java.util.Map;
public final class un5 extends zn5 {
    public final byte d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final xu3 q;
    public final fv5 r;
    public final fv5 s;
    public final jv5 t;
    public final long u;
    public final tn5 v;
    public final fv5 w;
    public final rn5 x;

    public un5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, xu3 xu3Var, List list2, List list3, tn5 tn5Var, Map map, List list4, rn5 rn5Var) {
        super(str, list, z3);
        long j6;
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = xu3Var;
        this.r = fv5.q(list2);
        this.s = fv5.q(list3);
        this.t = jv5.b(map);
        this.w = fv5.q(list4);
        this.x = rn5Var;
        if (!list3.isEmpty()) {
            pn5 pn5Var = (pn5) gth.c(list3);
            j6 = pn5Var.e + pn5Var.c;
            this.u = j6;
        } else if (!list2.isEmpty()) {
            rn5 rn5Var2 = (rn5) gth.c(list2);
            j6 = rn5Var2.e + rn5Var2.c;
            this.u = j6;
        } else {
            this.u = 0L;
            j6 = 0;
        }
        long j7 = -9223372036854775807L;
        if (j != -9223372036854775807L) {
            if (j >= 0) {
                j7 = Math.min(j6, j);
            } else {
                j7 = Math.max(0L, j6 + j);
            }
        }
        this.e = j7;
        this.f = j >= 0;
        this.v = tn5Var;
    }

    @Override
    public final Object a(List list) {
        return this;
    }
}
