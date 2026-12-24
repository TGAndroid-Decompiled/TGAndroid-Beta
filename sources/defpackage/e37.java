package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class e37 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public e37(bp2 bp2Var, long j, yo2 yo2Var, int i, int i2, boolean z, ct4 ct4Var) {
        this.f = bp2Var;
        this.b = j;
        this.h = yo2Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.n = ct4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e37.run():void");
    }

    public e37(x57 x57Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = x57Var;
        this.e = z;
        this.h = arrayList;
        this.c = i;
        this.b = j;
        this.d = i2;
        this.n = runnable;
    }

    public e37(h58 h58Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = h58Var;
        this.n = longSparseIntArray;
        this.h = arrayList;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
