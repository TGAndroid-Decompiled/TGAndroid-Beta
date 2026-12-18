package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class qn2 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qn2(zn2 zn2Var, long j, wn2 wn2Var, int i, int i2, boolean z, lu4 lu4Var) {
        this.f = zn2Var;
        this.d = j;
        this.h = wn2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = lu4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn2.run():void");
    }

    public qn2(l47 l47Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = l47Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public qn2(t38 t38Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = t38Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
