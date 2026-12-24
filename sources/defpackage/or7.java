package defpackage;

import org.telegram.tgnet.TLRPC;
public final class or7 implements Runnable {
    public final byte a = 2;
    public final et7 b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final Object h;

    public or7(et7 et7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = et7Var;
        this.c = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.f = j2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or7.run():void");
    }

    public or7(et7 et7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = et7Var;
        this.c = j;
        this.f = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public or7(ea9 ea9Var, int i, et7 et7Var, long j, long j2, int i2) {
        this.h = ea9Var;
        this.d = i;
        this.b = et7Var;
        this.c = j;
        this.f = j2;
        this.e = i2;
    }
}
