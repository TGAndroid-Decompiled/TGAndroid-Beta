package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class avb extends cvb {
    public final bc9 e;
    public final bc9 f;
    public final int[] g;
    public final int[] h;
    public final oq5 i;

    public avb(bc9 bc9Var, bc9 bc9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        bc9 bc9Var3 = bc9Var;
        int i3 = bc9Var3.d;
        int i4 = bc9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        hq5 p = kq5.p();
        int i7 = 0;
        while (i7 < i4) {
            bvb bvbVar = (bvb) bc9Var3.get(i7);
            if (i4 > i5 && Objects.equals(bvbVar.a, bvb.p)) {
                bvb bvbVar2 = new bvb();
                i = i7;
                i2 = i4;
                bvbVar2.b(new Object(), bvbVar.b, bvbVar.c, bvbVar.d, bvbVar.e, bvbVar.f, bvbVar.g, bvbVar.h, bvbVar.i, bvbVar.k, bvbVar.l, bvbVar.m, bvbVar.n, bvbVar.o);
                bvbVar2.j = bvbVar.j;
                bvbVar = bvbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(bvbVar);
            i7 = i + 1;
            bc9Var3 = bc9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        hq5 p2 = kq5.p();
        HashMap hashMap = new HashMap(iwe.a(bc9Var2.d));
        for (int i8 = 0; i8 < bc9Var2.d; i8++) {
            zub zubVar = (zub) bc9Var2.get(i8);
            if (zubVar.b == null) {
                zub zubVar2 = new zub();
                Object obj = zubVar.a;
                Object obj2 = new Object();
                int i9 = zubVar.c;
                long j = zubVar.d;
                long j2 = zubVar.e;
                ea eaVar = ea.c;
                zubVar2.h(obj, obj2, i9, j, j2, zubVar.f);
                zubVar = zubVar2;
            }
            p2.c(zubVar);
            Object obj3 = zubVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = oq5.b(hashMap);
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
        bc9 bc9Var = this.e;
        if (z) {
            return this.g[bc9Var.d - 1];
        }
        return bc9Var.d - 1;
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
    public final zub f(int i, zub zubVar, boolean z) {
        zub zubVar2 = (zub) this.f.get(i);
        Object obj = zubVar2.a;
        Object obj2 = zubVar2.b;
        int i2 = zubVar2.c;
        long j = zubVar2.d;
        long j2 = zubVar2.e;
        ea eaVar = ea.c;
        zubVar.h(obj, obj2, i2, j, j2, zubVar2.f);
        return zubVar;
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
        Object obj = ((zub) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final bvb m(int i, bvb bvbVar, long j) {
        bvb bvbVar2 = (bvb) this.e.get(i);
        bvbVar.b(bvbVar2.a, bvbVar2.b, bvbVar2.c, bvbVar2.d, bvbVar2.e, bvbVar2.f, bvbVar2.g, bvbVar2.h, bvbVar2.i, bvbVar2.k, bvbVar2.l, bvbVar2.m, bvbVar2.n, bvbVar2.o);
        bvbVar.j = bvbVar2.j;
        return bvbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
