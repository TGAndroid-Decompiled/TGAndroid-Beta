package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class nm2 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;
    public final Object h;
    public final Object n;

    public nm2(wm2 wm2Var, long j, tm2 tm2Var, int i, int i2, boolean z, xt4 xt4Var) {
        this.f = wm2Var;
        this.d = j;
        this.h = tm2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = xt4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nm2.run():void");
    }

    public nm2(py6 py6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = py6Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public nm2(px7 px7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = px7Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
