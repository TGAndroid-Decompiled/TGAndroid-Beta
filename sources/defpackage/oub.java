package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class oub extends qub {
    public final rb9 e;
    public final rb9 f;
    public final int[] g;
    public final int[] h;
    public final sp5 i;

    public oub(rb9 rb9Var, rb9 rb9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        rb9 rb9Var3 = rb9Var;
        int i3 = rb9Var3.d;
        int i4 = rb9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        lp5 p = op5.p();
        int i7 = 0;
        while (i7 < i4) {
            pub pubVar = (pub) rb9Var3.get(i7);
            if (i4 > i5 && Objects.equals(pubVar.a, pub.p)) {
                pub pubVar2 = new pub();
                i = i7;
                i2 = i4;
                pubVar2.b(new Object(), pubVar.b, pubVar.c, pubVar.d, pubVar.e, pubVar.f, pubVar.g, pubVar.h, pubVar.i, pubVar.k, pubVar.l, pubVar.m, pubVar.n, pubVar.o);
                pubVar2.j = pubVar.j;
                pubVar = pubVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(pubVar);
            i7 = i + 1;
            rb9Var3 = rb9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        lp5 p2 = op5.p();
        HashMap hashMap = new HashMap(rve.a(rb9Var2.d));
        for (int i8 = 0; i8 < rb9Var2.d; i8++) {
            nub nubVar = (nub) rb9Var2.get(i8);
            if (nubVar.b == null) {
                nub nubVar2 = new nub();
                Object obj = nubVar.a;
                Object obj2 = new Object();
                int i9 = nubVar.c;
                long j = nubVar.d;
                long j2 = nubVar.e;
                da daVar = da.c;
                nubVar2.h(obj, obj2, i9, j, j2, nubVar.f);
                nubVar = nubVar2;
            }
            p2.c(nubVar);
            Object obj3 = nubVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = sp5.b(hashMap);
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
        rb9 rb9Var = this.e;
        if (z) {
            return this.g[rb9Var.d - 1];
        }
        return rb9Var.d - 1;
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
    public final nub f(int i, nub nubVar, boolean z) {
        nub nubVar2 = (nub) this.f.get(i);
        Object obj = nubVar2.a;
        Object obj2 = nubVar2.b;
        int i2 = nubVar2.c;
        long j = nubVar2.d;
        long j2 = nubVar2.e;
        da daVar = da.c;
        nubVar.h(obj, obj2, i2, j, j2, nubVar2.f);
        return nubVar;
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
        Object obj = ((nub) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final pub m(int i, pub pubVar, long j) {
        pub pubVar2 = (pub) this.e.get(i);
        pubVar.b(pubVar2.a, pubVar2.b, pubVar2.c, pubVar2.d, pubVar2.e, pubVar2.f, pubVar2.g, pubVar2.h, pubVar2.i, pubVar2.k, pubVar2.l, pubVar2.m, pubVar2.n, pubVar2.o);
        pubVar.j = pubVar2.j;
        return pubVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
