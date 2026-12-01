package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class axb extends cxb {
    public final ce9 e;
    public final ce9 f;
    public final int[] g;
    public final int[] h;
    public final tr5 i;

    public axb(ce9 ce9Var, ce9 ce9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        ce9 ce9Var3 = ce9Var;
        int i3 = ce9Var3.d;
        int i4 = ce9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        mr5 p = pr5.p();
        int i7 = 0;
        while (i7 < i4) {
            bxb bxbVar = (bxb) ce9Var3.get(i7);
            if (i4 > i5 && Objects.equals(bxbVar.a, bxb.p)) {
                bxb bxbVar2 = new bxb();
                i = i7;
                i2 = i4;
                bxbVar2.b(new Object(), bxbVar.b, bxbVar.c, bxbVar.d, bxbVar.e, bxbVar.f, bxbVar.g, bxbVar.h, bxbVar.i, bxbVar.k, bxbVar.l, bxbVar.m, bxbVar.n, bxbVar.o);
                bxbVar2.j = bxbVar.j;
                bxbVar = bxbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(bxbVar);
            i7 = i + 1;
            ce9Var3 = ce9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        mr5 p2 = pr5.p();
        HashMap hashMap = new HashMap(vye.a(ce9Var2.d));
        for (int i8 = 0; i8 < ce9Var2.d; i8++) {
            zwb zwbVar = (zwb) ce9Var2.get(i8);
            if (zwbVar.b == null) {
                zwb zwbVar2 = new zwb();
                Object obj = zwbVar.a;
                Object obj2 = new Object();
                int i9 = zwbVar.c;
                long j = zwbVar.d;
                long j2 = zwbVar.e;
                da daVar = da.c;
                zwbVar2.h(obj, obj2, i9, j, j2, zwbVar.f);
                zwbVar = zwbVar2;
            }
            p2.c(zwbVar);
            Object obj3 = zwbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = tr5.b(hashMap);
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
        ce9 ce9Var = this.e;
        if (z) {
            return this.g[ce9Var.d - 1];
        }
        return ce9Var.d - 1;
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
    public final zwb f(int i, zwb zwbVar, boolean z) {
        zwb zwbVar2 = (zwb) this.f.get(i);
        Object obj = zwbVar2.a;
        Object obj2 = zwbVar2.b;
        int i2 = zwbVar2.c;
        long j = zwbVar2.d;
        long j2 = zwbVar2.e;
        da daVar = da.c;
        zwbVar.h(obj, obj2, i2, j, j2, zwbVar2.f);
        return zwbVar;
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
        Object obj = ((zwb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final bxb m(int i, bxb bxbVar, long j) {
        bxb bxbVar2 = (bxb) this.e.get(i);
        bxbVar.b(bxbVar2.a, bxbVar2.b, bxbVar2.c, bxbVar2.d, bxbVar2.e, bxbVar2.f, bxbVar2.g, bxbVar2.h, bxbVar2.i, bxbVar2.k, bxbVar2.l, bxbVar2.m, bxbVar2.n, bxbVar2.o);
        bxbVar.j = bxbVar2.j;
        return bxbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
