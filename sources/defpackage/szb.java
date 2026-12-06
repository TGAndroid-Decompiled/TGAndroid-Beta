package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class szb extends uzb {
    public final ig9 e;
    public final ig9 f;
    public final int[] g;
    public final int[] h;
    public final ct5 i;

    public szb(ig9 ig9Var, ig9 ig9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        ig9 ig9Var3 = ig9Var;
        int i3 = ig9Var3.d;
        int i4 = ig9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        vs5 p = ys5.p();
        int i7 = 0;
        while (i7 < i4) {
            tzb tzbVar = (tzb) ig9Var3.get(i7);
            if (i4 > i5 && Objects.equals(tzbVar.a, tzb.p)) {
                tzb tzbVar2 = new tzb();
                i = i7;
                i2 = i4;
                tzbVar2.b(new Object(), tzbVar.b, tzbVar.c, tzbVar.d, tzbVar.e, tzbVar.f, tzbVar.g, tzbVar.h, tzbVar.i, tzbVar.k, tzbVar.l, tzbVar.m, tzbVar.n, tzbVar.o);
                tzbVar2.j = tzbVar.j;
                tzbVar = tzbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(tzbVar);
            i7 = i + 1;
            ig9Var3 = ig9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        vs5 p2 = ys5.p();
        HashMap hashMap = new HashMap(o1f.a(ig9Var2.d));
        for (int i8 = 0; i8 < ig9Var2.d; i8++) {
            rzb rzbVar = (rzb) ig9Var2.get(i8);
            if (rzbVar.b == null) {
                rzb rzbVar2 = new rzb();
                Object obj = rzbVar.a;
                Object obj2 = new Object();
                int i9 = rzbVar.c;
                long j = rzbVar.d;
                long j2 = rzbVar.e;
                ga gaVar = ga.c;
                rzbVar2.h(obj, obj2, i9, j, j2, rzbVar.f);
                rzbVar = rzbVar2;
            }
            p2.c(rzbVar);
            Object obj3 = rzbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = ct5.b(hashMap);
    }

    @Override
    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (!z) {
            return 0;
        }
        return this.g[0];
    }

    @Override
    public final int b(Object obj) {
        Integer num = (Integer) this.i.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override
    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        ig9 ig9Var = this.e;
        if (z) {
            return this.g[ig9Var.d - 1];
        }
        return ig9Var.d - 1;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == c(z)) {
            if (i2 == 2) {
                return a(z);
            }
            return -1;
        } else if (z) {
            return this.g[this.h[i] + 1];
        } else {
            return i + 1;
        }
    }

    @Override
    public final rzb f(int i, rzb rzbVar, boolean z) {
        rzb rzbVar2 = (rzb) this.f.get(i);
        Object obj = rzbVar2.a;
        Object obj2 = rzbVar2.b;
        int i2 = rzbVar2.c;
        long j = rzbVar2.d;
        long j2 = rzbVar2.e;
        ga gaVar = ga.c;
        rzbVar.h(obj, obj2, i2, j, j2, rzbVar2.f);
        return rzbVar;
    }

    @Override
    public final int h() {
        return this.f.d;
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == a(z)) {
            if (i2 == 2) {
                return c(z);
            }
            return -1;
        } else if (z) {
            return this.g[this.h[i] - 1];
        } else {
            return i - 1;
        }
    }

    @Override
    public final Object l(int i) {
        Object obj = ((rzb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final tzb m(int i, tzb tzbVar, long j) {
        tzb tzbVar2 = (tzb) this.e.get(i);
        tzbVar.b(tzbVar2.a, tzbVar2.b, tzbVar2.c, tzbVar2.d, tzbVar2.e, tzbVar2.f, tzbVar2.g, tzbVar2.h, tzbVar2.i, tzbVar2.k, tzbVar2.l, tzbVar2.m, tzbVar2.n, tzbVar2.o);
        tzbVar.j = tzbVar2.j;
        return tzbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
