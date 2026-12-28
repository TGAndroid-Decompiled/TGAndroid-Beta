package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class bw6 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bw6(em2 em2Var, long j, bm2 bm2Var, int i, int i2, boolean z, dy3 dy3Var) {
        this.f = em2Var;
        this.b = j;
        this.h = bm2Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.n = dy3Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw6.run():void");
    }

    public bw6(sy6 sy6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = sy6Var;
        this.e = z;
        this.h = arrayList;
        this.c = i;
        this.b = j;
        this.d = i2;
        this.n = runnable;
    }

    public bw6(xx7 xx7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = xx7Var;
        this.n = longSparseIntArray;
        this.h = arrayList;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
