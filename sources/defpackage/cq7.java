package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cq7 implements Runnable {
    public final byte a = 1;
    public final sr7 b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final Object h;

    public cq7(sr7 sr7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = sr7Var;
        this.c = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.f = j2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.run():void");
    }

    public cq7(sr7 sr7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = sr7Var;
        this.c = j;
        this.f = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public cq7(t89 t89Var, int i, sr7 sr7Var, long j, long j2, int i2) {
        this.h = t89Var;
        this.d = i;
        this.b = sr7Var;
        this.c = j;
        this.f = j2;
        this.e = i2;
    }
}
