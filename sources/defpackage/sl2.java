package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class sl2 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;
    public final Object h;
    public final Object n;

    public sl2(bm2 bm2Var, long j, yl2 yl2Var, int i, int i2, boolean z, cq4 cq4Var) {
        this.f = bm2Var;
        this.d = j;
        this.h = yl2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = cq4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl2.run():void");
    }

    public sl2(sw6 sw6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = sw6Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public sl2(qv7 qv7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = qv7Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
