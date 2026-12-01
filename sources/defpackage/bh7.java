package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bh7 implements Runnable {
    public final byte a = 2;
    public final vi7 b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;
    public final Object h;

    public bh7(vi7 vi7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = vi7Var;
        this.c = j;
        this.e = i;
        this.h = inputChannel;
        this.f = i2;
        this.d = j2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh7.run():void");
    }

    public bh7(vi7 vi7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = vi7Var;
        this.c = j;
        this.d = j2;
        this.h = num;
        this.e = i;
        this.f = i2;
    }

    public bh7(lx8 lx8Var, int i, vi7 vi7Var, long j, long j2, int i2) {
        this.h = lx8Var;
        this.e = i;
        this.b = vi7Var;
        this.c = j;
        this.d = j2;
        this.f = i2;
    }
}
