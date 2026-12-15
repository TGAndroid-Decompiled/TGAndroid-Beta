package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kk7 implements Runnable {
    public final byte a = 1;
    public final am7 b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final Object h;

    public kk7(am7 am7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = am7Var;
        this.c = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.f = j2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk7.run():void");
    }

    public kk7(am7 am7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = am7Var;
        this.c = j;
        this.f = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public kk7(z19 z19Var, int i, am7 am7Var, long j, long j2, int i2) {
        this.h = z19Var;
        this.d = i;
        this.b = am7Var;
        this.c = j;
        this.f = j2;
        this.e = i2;
    }
}
