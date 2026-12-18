package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class sac extends uac {
    public final hp9 e;
    public final hp9 f;
    public final int[] g;
    public final int[] h;
    public final yz5 i;

    public sac(hp9 hp9Var, hp9 hp9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        hp9 hp9Var3 = hp9Var;
        int i3 = hp9Var3.d;
        int i4 = hp9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        sz5 p = uz5.p();
        int i7 = 0;
        while (i7 < i4) {
            tac tacVar = (tac) hp9Var3.get(i7);
            if (i4 > i5 && Objects.equals(tacVar.a, tac.p)) {
                tac tacVar2 = new tac();
                i = i7;
                i2 = i4;
                tacVar2.b(new Object(), tacVar.b, tacVar.c, tacVar.d, tacVar.e, tacVar.f, tacVar.g, tacVar.h, tacVar.i, tacVar.k, tacVar.l, tacVar.m, tacVar.n, tacVar.o);
                tacVar2.j = tacVar.j;
                tacVar = tacVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(tacVar);
            i7 = i + 1;
            hp9Var3 = hp9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        sz5 p2 = uz5.p();
        HashMap hashMap = new HashMap(xef.a(hp9Var2.d));
        for (int i8 = 0; i8 < hp9Var2.d; i8++) {
            rac racVar = (rac) hp9Var2.get(i8);
            if (racVar.b == null) {
                rac racVar2 = new rac();
                Object obj = racVar.a;
                Object obj2 = new Object();
                int i9 = racVar.c;
                long j = racVar.d;
                long j2 = racVar.e;
                ha haVar = ha.c;
                racVar2.h(obj, obj2, i9, j, j2, racVar.f);
                racVar = racVar2;
            }
            p2.c(racVar);
            Object obj3 = racVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = yz5.b(hashMap);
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
        hp9 hp9Var = this.e;
        if (z) {
            return this.g[hp9Var.d - 1];
        }
        return hp9Var.d - 1;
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
    public final rac f(int i, rac racVar, boolean z) {
        rac racVar2 = (rac) this.f.get(i);
        Object obj = racVar2.a;
        Object obj2 = racVar2.b;
        int i2 = racVar2.c;
        long j = racVar2.d;
        long j2 = racVar2.e;
        ha haVar = ha.c;
        racVar.h(obj, obj2, i2, j, j2, racVar2.f);
        return racVar;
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
        Object obj = ((rac) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final tac m(int i, tac tacVar, long j) {
        tac tacVar2 = (tac) this.e.get(i);
        tacVar.b(tacVar2.a, tacVar2.b, tacVar2.c, tacVar2.d, tacVar2.e, tacVar2.f, tacVar2.g, tacVar2.h, tacVar2.i, tacVar2.k, tacVar2.l, tacVar2.m, tacVar2.n, tacVar2.o);
        tacVar.j = tacVar2.j;
        return tacVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
