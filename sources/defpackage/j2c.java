package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class j2c extends l2c {
    public final li9 e;
    public final li9 f;
    public final int[] g;
    public final int[] h;
    public final fv5 i;

    public j2c(li9 li9Var, li9 li9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        li9 li9Var3 = li9Var;
        int i3 = li9Var3.d;
        int i4 = li9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        yu5 p = bv5.p();
        int i7 = 0;
        while (i7 < i4) {
            k2c k2cVar = (k2c) li9Var3.get(i7);
            if (i4 > i5 && Objects.equals(k2cVar.a, k2c.p)) {
                k2c k2cVar2 = new k2c();
                i = i7;
                i2 = i4;
                k2cVar2.b(new Object(), k2cVar.b, k2cVar.c, k2cVar.d, k2cVar.e, k2cVar.f, k2cVar.g, k2cVar.h, k2cVar.i, k2cVar.k, k2cVar.l, k2cVar.m, k2cVar.n, k2cVar.o);
                k2cVar2.j = k2cVar.j;
                k2cVar = k2cVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(k2cVar);
            i7 = i + 1;
            li9Var3 = li9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        yu5 p2 = bv5.p();
        HashMap hashMap = new HashMap(i4f.a(li9Var2.d));
        for (int i8 = 0; i8 < li9Var2.d; i8++) {
            i2c i2cVar = (i2c) li9Var2.get(i8);
            if (i2cVar.b == null) {
                i2c i2cVar2 = new i2c();
                Object obj = i2cVar.a;
                Object obj2 = new Object();
                int i9 = i2cVar.c;
                long j = i2cVar.d;
                long j2 = i2cVar.e;
                ha haVar = ha.c;
                i2cVar2.h(obj, obj2, i9, j, j2, i2cVar.f);
                i2cVar = i2cVar2;
            }
            p2.c(i2cVar);
            Object obj3 = i2cVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = fv5.b(hashMap);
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
        li9 li9Var = this.e;
        if (z) {
            return this.g[li9Var.d - 1];
        }
        return li9Var.d - 1;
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
    public final i2c f(int i, i2c i2cVar, boolean z) {
        i2c i2cVar2 = (i2c) this.f.get(i);
        Object obj = i2cVar2.a;
        Object obj2 = i2cVar2.b;
        int i2 = i2cVar2.c;
        long j = i2cVar2.d;
        long j2 = i2cVar2.e;
        ha haVar = ha.c;
        i2cVar.h(obj, obj2, i2, j, j2, i2cVar2.f);
        return i2cVar;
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
        Object obj = ((i2c) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final k2c m(int i, k2c k2cVar, long j) {
        k2c k2cVar2 = (k2c) this.e.get(i);
        k2cVar.b(k2cVar2.a, k2cVar2.b, k2cVar2.c, k2cVar2.d, k2cVar2.e, k2cVar2.f, k2cVar2.g, k2cVar2.h, k2cVar2.i, k2cVar2.k, k2cVar2.l, k2cVar2.m, k2cVar2.n, k2cVar2.o);
        k2cVar.j = k2cVar2.j;
        return k2cVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
