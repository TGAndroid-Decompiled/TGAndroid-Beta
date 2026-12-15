package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mk7 implements Runnable {
    public final byte a = 2;
    public final cm7 b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final Object h;

    public mk7(cm7 cm7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = cm7Var;
        this.c = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.f = j2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.run():void");
    }

    public mk7(cm7 cm7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = cm7Var;
        this.c = j;
        this.f = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public mk7(b29 b29Var, int i, cm7 cm7Var, long j, long j2, int i2) {
        this.h = b29Var;
        this.d = i;
        this.b = cm7Var;
        this.c = j;
        this.f = j2;
        this.e = i2;
    }
}
