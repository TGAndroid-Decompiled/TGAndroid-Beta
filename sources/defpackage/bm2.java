package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class bm2 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bm2(km2 km2Var, long j, hm2 hm2Var, int i, int i2, boolean z, it4 it4Var) {
        this.f = km2Var;
        this.d = j;
        this.h = hm2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = it4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm2.run():void");
    }

    public bm2(rx6 rx6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = rx6Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public bm2(pw7 pw7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = pw7Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
