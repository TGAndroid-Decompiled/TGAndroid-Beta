package defpackage;

import java.util.List;
import java.util.Map;
public final class mt5 extends rt5 {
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
    public final by3 q;
    public final x06 r;
    public final x06 s;
    public final b16 t;
    public final long u;
    public final lt5 v;
    public final x06 w;
    public final jt5 x;

    public mt5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, by3 by3Var, List list2, List list3, lt5 lt5Var, Map map, List list4, jt5 jt5Var) {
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
        this.q = by3Var;
        this.r = x06.q(list2);
        this.s = x06.q(list3);
        this.t = b16.b(map);
        this.w = x06.q(list4);
        this.x = jt5Var;
        if (!list3.isEmpty()) {
            ht5 ht5Var = (ht5) sdf.c(list3);
            j6 = ht5Var.e + ht5Var.c;
            this.u = j6;
        } else if (!list2.isEmpty()) {
            jt5 jt5Var2 = (jt5) sdf.c(list2);
            j6 = jt5Var2.e + jt5Var2.c;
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
        this.v = lt5Var;
    }

    @Override
    public final Object a(List list) {
        return this;
    }
}
