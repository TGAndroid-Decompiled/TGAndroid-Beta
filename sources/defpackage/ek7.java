package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ek7 implements Runnable {
    public final byte a = 2;
    public final wl7 b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;
    public final Object h;

    public ek7(wl7 wl7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = wl7Var;
        this.c = j;
        this.e = i;
        this.h = inputChannel;
        this.f = i2;
        this.d = j2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek7.run():void");
    }

    public ek7(wl7 wl7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = wl7Var;
        this.c = j;
        this.d = j2;
        this.h = num;
        this.e = i;
        this.f = i2;
    }

    public ek7(v19 v19Var, int i, wl7 wl7Var, long j, long j2, int i2) {
        this.h = v19Var;
        this.e = i;
        this.b = wl7Var;
        this.c = j;
        this.d = j2;
        this.f = i2;
    }
}
