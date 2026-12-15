package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class f2c extends h2c {
    public final ii9 e;
    public final ii9 f;
    public final int[] g;
    public final int[] h;
    public final cv5 i;

    public f2c(ii9 ii9Var, ii9 ii9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        ii9 ii9Var3 = ii9Var;
        int i3 = ii9Var3.d;
        int i4 = ii9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        vu5 p = yu5.p();
        int i7 = 0;
        while (i7 < i4) {
            g2c g2cVar = (g2c) ii9Var3.get(i7);
            if (i4 > i5 && Objects.equals(g2cVar.a, g2c.p)) {
                g2c g2cVar2 = new g2c();
                i = i7;
                i2 = i4;
                g2cVar2.b(new Object(), g2cVar.b, g2cVar.c, g2cVar.d, g2cVar.e, g2cVar.f, g2cVar.g, g2cVar.h, g2cVar.i, g2cVar.k, g2cVar.l, g2cVar.m, g2cVar.n, g2cVar.o);
                g2cVar2.j = g2cVar.j;
                g2cVar = g2cVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(g2cVar);
            i7 = i + 1;
            ii9Var3 = ii9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        vu5 p2 = yu5.p();
        HashMap hashMap = new HashMap(e4f.a(ii9Var2.d));
        for (int i8 = 0; i8 < ii9Var2.d; i8++) {
            e2c e2cVar = (e2c) ii9Var2.get(i8);
            if (e2cVar.b == null) {
                e2c e2cVar2 = new e2c();
                Object obj = e2cVar.a;
                Object obj2 = new Object();
                int i9 = e2cVar.c;
                long j = e2cVar.d;
                long j2 = e2cVar.e;
                ha haVar = ha.c;
                e2cVar2.h(obj, obj2, i9, j, j2, e2cVar.f);
                e2cVar = e2cVar2;
            }
            p2.c(e2cVar);
            Object obj3 = e2cVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = cv5.b(hashMap);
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
        ii9 ii9Var = this.e;
        if (z) {
            return this.g[ii9Var.d - 1];
        }
        return ii9Var.d - 1;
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
    public final e2c f(int i, e2c e2cVar, boolean z) {
        e2c e2cVar2 = (e2c) this.f.get(i);
        Object obj = e2cVar2.a;
        Object obj2 = e2cVar2.b;
        int i2 = e2cVar2.c;
        long j = e2cVar2.d;
        long j2 = e2cVar2.e;
        ha haVar = ha.c;
        e2cVar.h(obj, obj2, i2, j, j2, e2cVar2.f);
        return e2cVar;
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
        Object obj = ((e2c) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final g2c m(int i, g2c g2cVar, long j) {
        g2c g2cVar2 = (g2c) this.e.get(i);
        g2cVar.b(g2cVar2.a, g2cVar2.b, g2cVar2.c, g2cVar2.d, g2cVar2.e, g2cVar2.f, g2cVar2.g, g2cVar2.h, g2cVar2.i, g2cVar2.k, g2cVar2.l, g2cVar2.m, g2cVar2.n, g2cVar2.o);
        g2cVar.j = g2cVar2.j;
        return g2cVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
