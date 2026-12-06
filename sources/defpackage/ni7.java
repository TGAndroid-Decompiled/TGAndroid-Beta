package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ni7 implements Runnable {
    public final byte a = 0;
    public final gk7 b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;
    public final Object h;

    public ni7(gk7 gk7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = gk7Var;
        this.c = j;
        this.e = i;
        this.h = inputChannel;
        this.f = i2;
        this.d = j2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni7.run():void");
    }

    public ni7(gk7 gk7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = gk7Var;
        this.c = j;
        this.d = j2;
        this.h = num;
        this.e = i;
        this.f = i2;
    }

    public ni7(vz8 vz8Var, int i, gk7 gk7Var, long j, long j2, int i2) {
        this.h = vz8Var;
        this.e = i;
        this.b = gk7Var;
        this.c = j;
        this.d = j2;
        this.f = i2;
    }
}
