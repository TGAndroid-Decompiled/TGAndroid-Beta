package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class uxb extends wxb {
    public final se9 e;
    public final se9 f;
    public final int[] g;
    public final int[] h;
    public final ms5 i;

    public uxb(se9 se9Var, se9 se9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        se9 se9Var3 = se9Var;
        int i3 = se9Var3.d;
        int i4 = se9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        fs5 p = is5.p();
        int i7 = 0;
        while (i7 < i4) {
            vxb vxbVar = (vxb) se9Var3.get(i7);
            if (i4 > i5 && Objects.equals(vxbVar.a, vxb.p)) {
                vxb vxbVar2 = new vxb();
                i = i7;
                i2 = i4;
                vxbVar2.b(new Object(), vxbVar.b, vxbVar.c, vxbVar.d, vxbVar.e, vxbVar.f, vxbVar.g, vxbVar.h, vxbVar.i, vxbVar.k, vxbVar.l, vxbVar.m, vxbVar.n, vxbVar.o);
                vxbVar2.j = vxbVar.j;
                vxbVar = vxbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(vxbVar);
            i7 = i + 1;
            se9Var3 = se9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        fs5 p2 = is5.p();
        HashMap hashMap = new HashMap(tze.a(se9Var2.d));
        for (int i8 = 0; i8 < se9Var2.d; i8++) {
            txb txbVar = (txb) se9Var2.get(i8);
            if (txbVar.b == null) {
                txb txbVar2 = new txb();
                Object obj = txbVar.a;
                Object obj2 = new Object();
                int i9 = txbVar.c;
                long j = txbVar.d;
                long j2 = txbVar.e;
                ea eaVar = ea.c;
                txbVar2.h(obj, obj2, i9, j, j2, txbVar.f);
                txbVar = txbVar2;
            }
            p2.c(txbVar);
            Object obj3 = txbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = ms5.b(hashMap);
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
        se9 se9Var = this.e;
        if (z) {
            return this.g[se9Var.d - 1];
        }
        return se9Var.d - 1;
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
    public final txb f(int i, txb txbVar, boolean z) {
        txb txbVar2 = (txb) this.f.get(i);
        Object obj = txbVar2.a;
        Object obj2 = txbVar2.b;
        int i2 = txbVar2.c;
        long j = txbVar2.d;
        long j2 = txbVar2.e;
        ea eaVar = ea.c;
        txbVar.h(obj, obj2, i2, j, j2, txbVar2.f);
        return txbVar;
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
        Object obj = ((txb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final vxb m(int i, vxb vxbVar, long j) {
        vxb vxbVar2 = (vxb) this.e.get(i);
        vxbVar.b(vxbVar2.a, vxbVar2.b, vxbVar2.c, vxbVar2.d, vxbVar2.e, vxbVar2.f, vxbVar2.g, vxbVar2.h, vxbVar2.i, vxbVar2.k, vxbVar2.l, vxbVar2.m, vxbVar2.n, vxbVar2.o);
        vxbVar.j = vxbVar2.j;
        return vxbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
