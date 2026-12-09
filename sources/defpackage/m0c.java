package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class m0c extends o0c {
    public final mh9 e;
    public final mh9 f;
    public final int[] g;
    public final int[] h;
    public final gu5 i;

    public m0c(mh9 mh9Var, mh9 mh9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        mh9 mh9Var3 = mh9Var;
        int i3 = mh9Var3.d;
        int i4 = mh9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        zt5 p = cu5.p();
        int i7 = 0;
        while (i7 < i4) {
            n0c n0cVar = (n0c) mh9Var3.get(i7);
            if (i4 > i5 && Objects.equals(n0cVar.a, n0c.p)) {
                n0c n0cVar2 = new n0c();
                i = i7;
                i2 = i4;
                n0cVar2.b(new Object(), n0cVar.b, n0cVar.c, n0cVar.d, n0cVar.e, n0cVar.f, n0cVar.g, n0cVar.h, n0cVar.i, n0cVar.k, n0cVar.l, n0cVar.m, n0cVar.n, n0cVar.o);
                n0cVar2.j = n0cVar.j;
                n0cVar = n0cVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(n0cVar);
            i7 = i + 1;
            mh9Var3 = mh9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        zt5 p2 = cu5.p();
        HashMap hashMap = new HashMap(j2f.a(mh9Var2.d));
        for (int i8 = 0; i8 < mh9Var2.d; i8++) {
            l0c l0cVar = (l0c) mh9Var2.get(i8);
            if (l0cVar.b == null) {
                l0c l0cVar2 = new l0c();
                Object obj = l0cVar.a;
                Object obj2 = new Object();
                int i9 = l0cVar.c;
                long j = l0cVar.d;
                long j2 = l0cVar.e;
                ga gaVar = ga.c;
                l0cVar2.h(obj, obj2, i9, j, j2, l0cVar.f);
                l0cVar = l0cVar2;
            }
            p2.c(l0cVar);
            Object obj3 = l0cVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = gu5.b(hashMap);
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
        mh9 mh9Var = this.e;
        if (z) {
            return this.g[mh9Var.d - 1];
        }
        return mh9Var.d - 1;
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
    public final l0c f(int i, l0c l0cVar, boolean z) {
        l0c l0cVar2 = (l0c) this.f.get(i);
        Object obj = l0cVar2.a;
        Object obj2 = l0cVar2.b;
        int i2 = l0cVar2.c;
        long j = l0cVar2.d;
        long j2 = l0cVar2.e;
        ga gaVar = ga.c;
        l0cVar.h(obj, obj2, i2, j, j2, l0cVar2.f);
        return l0cVar;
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
        Object obj = ((l0c) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final n0c m(int i, n0c n0cVar, long j) {
        n0c n0cVar2 = (n0c) this.e.get(i);
        n0cVar.b(n0cVar2.a, n0cVar2.b, n0cVar2.c, n0cVar2.d, n0cVar2.e, n0cVar2.f, n0cVar2.g, n0cVar2.h, n0cVar2.i, n0cVar2.k, n0cVar2.l, n0cVar2.m, n0cVar2.n, n0cVar2.o);
        n0cVar.j = n0cVar2.j;
        return n0cVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
