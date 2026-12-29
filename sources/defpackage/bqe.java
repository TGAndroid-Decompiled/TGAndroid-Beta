package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class bqe extends dqe {
    public final gj9 e;
    public final gj9 f;
    public final int[] g;
    public final int[] h;
    public final jv5 i;

    public bqe(gj9 gj9Var, gj9 gj9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        gj9 gj9Var3 = gj9Var;
        int i3 = gj9Var3.d;
        int i4 = gj9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        dv5 p = fv5.p();
        int i7 = 0;
        while (i7 < i4) {
            cqe cqeVar = (cqe) gj9Var3.get(i7);
            if (i4 > i5 && Objects.equals(cqeVar.a, cqe.p)) {
                cqe cqeVar2 = new cqe();
                i = i7;
                i2 = i4;
                cqeVar2.b(new Object(), cqeVar.b, cqeVar.c, cqeVar.d, cqeVar.e, cqeVar.f, cqeVar.g, cqeVar.h, cqeVar.i, cqeVar.k, cqeVar.l, cqeVar.m, cqeVar.n, cqeVar.o);
                cqeVar2.j = cqeVar.j;
                cqeVar = cqeVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(cqeVar);
            i7 = i + 1;
            gj9Var3 = gj9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        dv5 p2 = fv5.p();
        HashMap hashMap = new HashMap(zuh.a(gj9Var2.d));
        for (int i8 = 0; i8 < gj9Var2.d; i8++) {
            aqe aqeVar = (aqe) gj9Var2.get(i8);
            if (aqeVar.b == null) {
                aqe aqeVar2 = new aqe();
                Object obj = aqeVar.a;
                Object obj2 = new Object();
                int i9 = aqeVar.c;
                long j = aqeVar.d;
                long j2 = aqeVar.e;
                fa faVar = fa.c;
                aqeVar2.h(obj, obj2, i9, j, j2, aqeVar.f);
                aqeVar = aqeVar2;
            }
            p2.c(aqeVar);
            Object obj3 = aqeVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = jv5.b(hashMap);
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
        gj9 gj9Var = this.e;
        if (z) {
            return this.g[gj9Var.d - 1];
        }
        return gj9Var.d - 1;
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
    public final aqe f(int i, aqe aqeVar, boolean z) {
        aqe aqeVar2 = (aqe) this.f.get(i);
        Object obj = aqeVar2.a;
        Object obj2 = aqeVar2.b;
        int i2 = aqeVar2.c;
        long j = aqeVar2.d;
        long j2 = aqeVar2.e;
        fa faVar = fa.c;
        aqeVar.h(obj, obj2, i2, j, j2, aqeVar2.f);
        return aqeVar;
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
        Object obj = ((aqe) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final cqe m(int i, cqe cqeVar, long j) {
        cqe cqeVar2 = (cqe) this.e.get(i);
        cqeVar.b(cqeVar2.a, cqeVar2.b, cqeVar2.c, cqeVar2.d, cqeVar2.e, cqeVar2.f, cqeVar2.g, cqeVar2.h, cqeVar2.i, cqeVar2.k, cqeVar2.l, cqeVar2.m, cqeVar2.n, cqeVar2.o);
        cqeVar.j = cqeVar2.j;
        return cqeVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
