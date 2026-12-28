package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class ane extends cne {
    public final oh9 e;
    public final oh9 f;
    public final int[] g;
    public final int[] h;
    public final hv5 i;

    public ane(oh9 oh9Var, oh9 oh9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        oh9 oh9Var3 = oh9Var;
        int i3 = oh9Var3.d;
        int i4 = oh9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        bv5 p = dv5.p();
        int i7 = 0;
        while (i7 < i4) {
            bne bneVar = (bne) oh9Var3.get(i7);
            if (i4 > i5 && Objects.equals(bneVar.a, bne.p)) {
                bne bneVar2 = new bne();
                i = i7;
                i2 = i4;
                bneVar2.b(new Object(), bneVar.b, bneVar.c, bneVar.d, bneVar.e, bneVar.f, bneVar.g, bneVar.h, bneVar.i, bneVar.k, bneVar.l, bneVar.m, bneVar.n, bneVar.o);
                bneVar2.j = bneVar.j;
                bneVar = bneVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(bneVar);
            i7 = i + 1;
            oh9Var3 = oh9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        bv5 p2 = dv5.p();
        HashMap hashMap = new HashMap(irh.a(oh9Var2.d));
        for (int i8 = 0; i8 < oh9Var2.d; i8++) {
            zme zmeVar = (zme) oh9Var2.get(i8);
            if (zmeVar.b == null) {
                zme zmeVar2 = new zme();
                Object obj = zmeVar.a;
                Object obj2 = new Object();
                int i9 = zmeVar.c;
                long j = zmeVar.d;
                long j2 = zmeVar.e;
                fa faVar = fa.c;
                zmeVar2.h(obj, obj2, i9, j, j2, zmeVar.f);
                zmeVar = zmeVar2;
            }
            p2.c(zmeVar);
            Object obj3 = zmeVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = hv5.b(hashMap);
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
        oh9 oh9Var = this.e;
        if (z) {
            return this.g[oh9Var.d - 1];
        }
        return oh9Var.d - 1;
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
    public final zme f(int i, zme zmeVar, boolean z) {
        zme zmeVar2 = (zme) this.f.get(i);
        Object obj = zmeVar2.a;
        Object obj2 = zmeVar2.b;
        int i2 = zmeVar2.c;
        long j = zmeVar2.d;
        long j2 = zmeVar2.e;
        fa faVar = fa.c;
        zmeVar.h(obj, obj2, i2, j, j2, zmeVar2.f);
        return zmeVar;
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
        Object obj = ((zme) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final bne m(int i, bne bneVar, long j) {
        bne bneVar2 = (bne) this.e.get(i);
        bneVar.b(bneVar2.a, bneVar2.b, bneVar2.c, bneVar2.d, bneVar2.e, bneVar2.f, bneVar2.g, bneVar2.h, bneVar2.i, bneVar2.k, bneVar2.l, bneVar2.m, bneVar2.n, bneVar2.o);
        bneVar.j = bneVar2.j;
        return bneVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
