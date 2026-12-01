package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class fl2 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;
    public final Object h;
    public final Object n;

    public fl2(ol2 ol2Var, long j, ll2 ll2Var, int i, int i2, boolean z, zo4 zo4Var) {
        this.f = ol2Var;
        this.d = j;
        this.h = ll2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = zo4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl2.run():void");
    }

    public fl2(nv6 nv6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = nv6Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public fl2(pt7 pt7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = pt7Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
