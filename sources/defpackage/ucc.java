package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class ucc extends wcc {
    public final zq9 e;
    public final zq9 f;
    public final int[] g;
    public final int[] h;
    public final f16 i;

    public ucc(zq9 zq9Var, zq9 zq9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        zq9 zq9Var3 = zq9Var;
        int i3 = zq9Var3.d;
        int i4 = zq9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        z06 p = b16.p();
        int i7 = 0;
        while (i7 < i4) {
            vcc vccVar = (vcc) zq9Var3.get(i7);
            if (i4 > i5 && Objects.equals(vccVar.a, vcc.p)) {
                vcc vccVar2 = new vcc();
                i = i7;
                i2 = i4;
                vccVar2.b(new Object(), vccVar.b, vccVar.c, vccVar.d, vccVar.e, vccVar.f, vccVar.g, vccVar.h, vccVar.i, vccVar.k, vccVar.l, vccVar.m, vccVar.n, vccVar.o);
                vccVar2.j = vccVar.j;
                vccVar = vccVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(vccVar);
            i7 = i + 1;
            zq9Var3 = zq9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        z06 p2 = b16.p();
        HashMap hashMap = new HashMap(khf.a(zq9Var2.d));
        for (int i8 = 0; i8 < zq9Var2.d; i8++) {
            tcc tccVar = (tcc) zq9Var2.get(i8);
            if (tccVar.b == null) {
                tcc tccVar2 = new tcc();
                Object obj = tccVar.a;
                Object obj2 = new Object();
                int i9 = tccVar.c;
                long j = tccVar.d;
                long j2 = tccVar.e;
                ha haVar = ha.c;
                tccVar2.h(obj, obj2, i9, j, j2, tccVar.f);
                tccVar = tccVar2;
            }
            p2.c(tccVar);
            Object obj3 = tccVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = f16.b(hashMap);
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
        zq9 zq9Var = this.e;
        if (z) {
            return this.g[zq9Var.d - 1];
        }
        return zq9Var.d - 1;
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
    public final tcc f(int i, tcc tccVar, boolean z) {
        tcc tccVar2 = (tcc) this.f.get(i);
        Object obj = tccVar2.a;
        Object obj2 = tccVar2.b;
        int i2 = tccVar2.c;
        long j = tccVar2.d;
        long j2 = tccVar2.e;
        ha haVar = ha.c;
        tccVar.h(obj, obj2, i2, j, j2, tccVar2.f);
        return tccVar;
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
        Object obj = ((tcc) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final vcc m(int i, vcc vccVar, long j) {
        vcc vccVar2 = (vcc) this.e.get(i);
        vccVar.b(vccVar2.a, vccVar2.b, vccVar2.c, vccVar2.d, vccVar2.e, vccVar2.f, vccVar2.g, vccVar2.h, vccVar2.i, vccVar2.k, vccVar2.l, vccVar2.m, vccVar2.n, vccVar2.o);
        vccVar.j = vccVar2.j;
        return vccVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
