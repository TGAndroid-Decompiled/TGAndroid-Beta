package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class h2c extends j2c {
    public final ji9 e;
    public final ji9 f;
    public final int[] g;
    public final int[] h;
    public final dv5 i;

    public h2c(ji9 ji9Var, ji9 ji9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        ji9 ji9Var3 = ji9Var;
        int i3 = ji9Var3.d;
        int i4 = ji9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        m7f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        wu5 p = zu5.p();
        int i7 = 0;
        while (i7 < i4) {
            i2c i2cVar = (i2c) ji9Var3.get(i7);
            if (i4 > i5 && Objects.equals(i2cVar.a, i2c.p)) {
                i2c i2cVar2 = new i2c();
                i = i7;
                i2 = i4;
                i2cVar2.b(new Object(), i2cVar.b, i2cVar.c, i2cVar.d, i2cVar.e, i2cVar.f, i2cVar.g, i2cVar.h, i2cVar.i, i2cVar.k, i2cVar.l, i2cVar.m, i2cVar.n, i2cVar.o);
                i2cVar2.j = i2cVar.j;
                i2cVar = i2cVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(i2cVar);
            i7 = i + 1;
            ji9Var3 = ji9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        wu5 p2 = zu5.p();
        HashMap hashMap = new HashMap(g4f.a(ji9Var2.d));
        for (int i8 = 0; i8 < ji9Var2.d; i8++) {
            g2c g2cVar = (g2c) ji9Var2.get(i8);
            if (g2cVar.b == null) {
                g2c g2cVar2 = new g2c();
                Object obj = g2cVar.a;
                Object obj2 = new Object();
                int i9 = g2cVar.c;
                long j = g2cVar.d;
                long j2 = g2cVar.e;
                ha haVar = ha.c;
                g2cVar2.h(obj, obj2, i9, j, j2, g2cVar.f);
                g2cVar = g2cVar2;
            }
            p2.c(g2cVar);
            Object obj3 = g2cVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = dv5.b(hashMap);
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
        ji9 ji9Var = this.e;
        if (z) {
            return this.g[ji9Var.d - 1];
        }
        return ji9Var.d - 1;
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
    public final g2c f(int i, g2c g2cVar, boolean z) {
        g2c g2cVar2 = (g2c) this.f.get(i);
        Object obj = g2cVar2.a;
        Object obj2 = g2cVar2.b;
        int i2 = g2cVar2.c;
        long j = g2cVar2.d;
        long j2 = g2cVar2.e;
        ha haVar = ha.c;
        g2cVar.h(obj, obj2, i2, j, j2, g2cVar2.f);
        return g2cVar;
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
        Object obj = ((g2c) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final i2c m(int i, i2c i2cVar, long j) {
        i2c i2cVar2 = (i2c) this.e.get(i);
        i2cVar.b(i2cVar2.a, i2cVar2.b, i2cVar2.c, i2cVar2.d, i2cVar2.e, i2cVar2.f, i2cVar2.g, i2cVar2.h, i2cVar2.i, i2cVar2.k, i2cVar2.l, i2cVar2.m, i2cVar2.n, i2cVar2.o);
        i2cVar.j = i2cVar2.j;
        return i2cVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
