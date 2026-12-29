package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class hx6 implements Runnable {
    public final byte a = 2;
    public final long b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public hx6(fm2 fm2Var, long j, cm2 cm2Var, int i, int i2, boolean z, ey3 ey3Var) {
        this.f = fm2Var;
        this.b = j;
        this.h = cm2Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.n = ey3Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx6.run():void");
    }

    public hx6(zz6 zz6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = zz6Var;
        this.e = z;
        this.h = arrayList;
        this.c = i;
        this.b = j;
        this.d = i2;
        this.n = runnable;
    }

    public hx6(dz7 dz7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = dz7Var;
        this.n = longSparseIntArray;
        this.h = arrayList;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
