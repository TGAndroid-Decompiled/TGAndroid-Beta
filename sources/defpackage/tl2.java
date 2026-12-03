package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class tl2 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;
    public final Object h;
    public final Object n;

    public tl2(cm2 cm2Var, long j, zl2 zl2Var, int i, int i2, boolean z, up4 up4Var) {
        this.f = cm2Var;
        this.d = j;
        this.h = zl2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = up4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl2.run():void");
    }

    public tl2(iw6 iw6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = iw6Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public tl2(fu7 fu7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = fu7Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
