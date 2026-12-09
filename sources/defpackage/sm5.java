package defpackage;

import java.util.List;
import java.util.Map;
public final class sm5 extends xm5 {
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
    public final st3 q;
    public final cu5 r;
    public final cu5 s;
    public final gu5 t;
    public final long u;
    public final rm5 v;
    public final cu5 w;
    public final pm5 x;

    public sm5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, st3 st3Var, List list2, List list3, rm5 rm5Var, Map map, List list4, pm5 pm5Var) {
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
        this.q = st3Var;
        this.r = cu5.q(list2);
        this.s = cu5.q(list3);
        this.t = gu5.b(map);
        this.w = cu5.q(list4);
        this.x = pm5Var;
        if (!list3.isEmpty()) {
            nm5 nm5Var = (nm5) nze.b(list3);
            j6 = nm5Var.e + nm5Var.c;
            this.u = j6;
        } else if (!list2.isEmpty()) {
            pm5 pm5Var2 = (pm5) nze.b(list2);
            j6 = pm5Var2.e + pm5Var2.c;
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
        this.v = rm5Var;
    }

    @Override
    public final Object a(List list) {
        return this;
    }
}
