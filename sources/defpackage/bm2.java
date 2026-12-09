package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class bm2 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bm2(km2 km2Var, long j, hm2 hm2Var, int i, int i2, boolean z, kt4 kt4Var) {
        this.f = km2Var;
        this.d = j;
        this.h = hm2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = kt4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm2.run():void");
    }

    public bm2(dy6 dy6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = dy6Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public bm2(cx7 cx7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = cx7Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
