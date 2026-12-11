package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class h0c extends j0c {
    public final dh9 e;
    public final dh9 f;
    public final int[] g;
    public final int[] h;
    public final fu5 i;

    public h0c(dh9 dh9Var, dh9 dh9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        dh9 dh9Var3 = dh9Var;
        int i3 = dh9Var3.d;
        int i4 = dh9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        yt5 p = bu5.p();
        int i7 = 0;
        while (i7 < i4) {
            i0c i0cVar = (i0c) dh9Var3.get(i7);
            if (i4 > i5 && Objects.equals(i0cVar.a, i0c.p)) {
                i0c i0cVar2 = new i0c();
                i = i7;
                i2 = i4;
                i0cVar2.b(new Object(), i0cVar.b, i0cVar.c, i0cVar.d, i0cVar.e, i0cVar.f, i0cVar.g, i0cVar.h, i0cVar.i, i0cVar.k, i0cVar.l, i0cVar.m, i0cVar.n, i0cVar.o);
                i0cVar2.j = i0cVar.j;
                i0cVar = i0cVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(i0cVar);
            i7 = i + 1;
            dh9Var3 = dh9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        yt5 p2 = bu5.p();
        HashMap hashMap = new HashMap(a2f.a(dh9Var2.d));
        for (int i8 = 0; i8 < dh9Var2.d; i8++) {
            g0c g0cVar = (g0c) dh9Var2.get(i8);
            if (g0cVar.b == null) {
                g0c g0cVar2 = new g0c();
                Object obj = g0cVar.a;
                Object obj2 = new Object();
                int i9 = g0cVar.c;
                long j = g0cVar.d;
                long j2 = g0cVar.e;
                ga gaVar = ga.c;
                g0cVar2.h(obj, obj2, i9, j, j2, g0cVar.f);
                g0cVar = g0cVar2;
            }
            p2.c(g0cVar);
            Object obj3 = g0cVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = fu5.b(hashMap);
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
        dh9 dh9Var = this.e;
        if (z) {
            return this.g[dh9Var.d - 1];
        }
        return dh9Var.d - 1;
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
    public final g0c f(int i, g0c g0cVar, boolean z) {
        g0c g0cVar2 = (g0c) this.f.get(i);
        Object obj = g0cVar2.a;
        Object obj2 = g0cVar2.b;
        int i2 = g0cVar2.c;
        long j = g0cVar2.d;
        long j2 = g0cVar2.e;
        ga gaVar = ga.c;
        g0cVar.h(obj, obj2, i2, j, j2, g0cVar2.f);
        return g0cVar;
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
        Object obj = ((g0c) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final i0c m(int i, i0c i0cVar, long j) {
        i0c i0cVar2 = (i0c) this.e.get(i);
        i0cVar.b(i0cVar2.a, i0cVar2.b, i0cVar2.c, i0cVar2.d, i0cVar2.e, i0cVar2.f, i0cVar2.g, i0cVar2.h, i0cVar2.i, i0cVar2.k, i0cVar2.l, i0cVar2.m, i0cVar2.n, i0cVar2.o);
        i0cVar.j = i0cVar2.j;
        return i0cVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
