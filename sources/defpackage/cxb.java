package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class cxb extends exb {
    public final de9 e;
    public final de9 f;
    public final int[] g;
    public final int[] h;
    public final sr5 i;

    public cxb(de9 de9Var, de9 de9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        de9 de9Var3 = de9Var;
        int i3 = de9Var3.d;
        int i4 = de9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        lr5 p = or5.p();
        int i7 = 0;
        while (i7 < i4) {
            dxb dxbVar = (dxb) de9Var3.get(i7);
            if (i4 > i5 && Objects.equals(dxbVar.a, dxb.p)) {
                dxb dxbVar2 = new dxb();
                i = i7;
                i2 = i4;
                dxbVar2.b(new Object(), dxbVar.b, dxbVar.c, dxbVar.d, dxbVar.e, dxbVar.f, dxbVar.g, dxbVar.h, dxbVar.i, dxbVar.k, dxbVar.l, dxbVar.m, dxbVar.n, dxbVar.o);
                dxbVar2.j = dxbVar.j;
                dxbVar = dxbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(dxbVar);
            i7 = i + 1;
            de9Var3 = de9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        lr5 p2 = or5.p();
        HashMap hashMap = new HashMap(wye.a(de9Var2.d));
        for (int i8 = 0; i8 < de9Var2.d; i8++) {
            bxb bxbVar = (bxb) de9Var2.get(i8);
            if (bxbVar.b == null) {
                bxb bxbVar2 = new bxb();
                Object obj = bxbVar.a;
                Object obj2 = new Object();
                int i9 = bxbVar.c;
                long j = bxbVar.d;
                long j2 = bxbVar.e;
                da daVar = da.c;
                bxbVar2.h(obj, obj2, i9, j, j2, bxbVar.f);
                bxbVar = bxbVar2;
            }
            p2.c(bxbVar);
            Object obj3 = bxbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = sr5.b(hashMap);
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
        de9 de9Var = this.e;
        if (z) {
            return this.g[de9Var.d - 1];
        }
        return de9Var.d - 1;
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
    public final bxb f(int i, bxb bxbVar, boolean z) {
        bxb bxbVar2 = (bxb) this.f.get(i);
        Object obj = bxbVar2.a;
        Object obj2 = bxbVar2.b;
        int i2 = bxbVar2.c;
        long j = bxbVar2.d;
        long j2 = bxbVar2.e;
        da daVar = da.c;
        bxbVar.h(obj, obj2, i2, j, j2, bxbVar2.f);
        return bxbVar;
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
        Object obj = ((bxb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final dxb m(int i, dxb dxbVar, long j) {
        dxb dxbVar2 = (dxb) this.e.get(i);
        dxbVar.b(dxbVar2.a, dxbVar2.b, dxbVar2.c, dxbVar2.d, dxbVar2.e, dxbVar2.f, dxbVar2.g, dxbVar2.h, dxbVar2.i, dxbVar2.k, dxbVar2.l, dxbVar2.m, dxbVar2.n, dxbVar2.o);
        dxbVar.j = dxbVar2.j;
        return dxbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
