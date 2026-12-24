package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class bx6 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bx6(vm2 vm2Var, long j, sm2 sm2Var, int i, int i2, boolean z, xq4 xq4Var) {
        this.f = vm2Var;
        this.b = j;
        this.h = sm2Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.n = xq4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx6.run():void");
    }

    public bx6(uz6 uz6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = uz6Var;
        this.e = z;
        this.h = arrayList;
        this.c = i;
        this.b = j;
        this.d = i2;
        this.n = runnable;
    }

    public bx6(vy7 vy7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = vy7Var;
        this.n = longSparseIntArray;
        this.h = arrayList;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
