package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class lzb extends nzb {
    public final yf9 e;
    public final yf9 f;
    public final int[] g;
    public final int[] h;
    public final vs5 i;

    public lzb(yf9 yf9Var, yf9 yf9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        yf9 yf9Var3 = yf9Var;
        int i3 = yf9Var3.d;
        int i4 = yf9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        os5 p = rs5.p();
        int i7 = 0;
        while (i7 < i4) {
            mzb mzbVar = (mzb) yf9Var3.get(i7);
            if (i4 > i5 && Objects.equals(mzbVar.a, mzb.p)) {
                mzb mzbVar2 = new mzb();
                i = i7;
                i2 = i4;
                mzbVar2.b(new Object(), mzbVar.b, mzbVar.c, mzbVar.d, mzbVar.e, mzbVar.f, mzbVar.g, mzbVar.h, mzbVar.i, mzbVar.k, mzbVar.l, mzbVar.m, mzbVar.n, mzbVar.o);
                mzbVar2.j = mzbVar.j;
                mzbVar = mzbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(mzbVar);
            i7 = i + 1;
            yf9Var3 = yf9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        os5 p2 = rs5.p();
        HashMap hashMap = new HashMap(k1f.a(yf9Var2.d));
        for (int i8 = 0; i8 < yf9Var2.d; i8++) {
            kzb kzbVar = (kzb) yf9Var2.get(i8);
            if (kzbVar.b == null) {
                kzb kzbVar2 = new kzb();
                Object obj = kzbVar.a;
                Object obj2 = new Object();
                int i9 = kzbVar.c;
                long j = kzbVar.d;
                long j2 = kzbVar.e;
                ea eaVar = ea.c;
                kzbVar2.h(obj, obj2, i9, j, j2, kzbVar.f);
                kzbVar = kzbVar2;
            }
            p2.c(kzbVar);
            Object obj3 = kzbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = vs5.b(hashMap);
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
        yf9 yf9Var = this.e;
        if (z) {
            return this.g[yf9Var.d - 1];
        }
        return yf9Var.d - 1;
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
    public final kzb f(int i, kzb kzbVar, boolean z) {
        kzb kzbVar2 = (kzb) this.f.get(i);
        Object obj = kzbVar2.a;
        Object obj2 = kzbVar2.b;
        int i2 = kzbVar2.c;
        long j = kzbVar2.d;
        long j2 = kzbVar2.e;
        ea eaVar = ea.c;
        kzbVar.h(obj, obj2, i2, j, j2, kzbVar2.f);
        return kzbVar;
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
        Object obj = ((kzb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final mzb m(int i, mzb mzbVar, long j) {
        mzb mzbVar2 = (mzb) this.e.get(i);
        mzbVar.b(mzbVar2.a, mzbVar2.b, mzbVar2.c, mzbVar2.d, mzbVar2.e, mzbVar2.f, mzbVar2.g, mzbVar2.h, mzbVar2.i, mzbVar2.k, mzbVar2.l, mzbVar2.m, mzbVar2.n, mzbVar2.o);
        mzbVar.j = mzbVar2.j;
        return mzbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
