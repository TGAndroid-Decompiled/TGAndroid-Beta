package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nl7 implements Runnable {
    public final byte a = 1;
    public final en7 b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final Object h;

    public nl7(en7 en7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = en7Var;
        this.c = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.f = j2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl7.run():void");
    }

    public nl7(en7 en7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = en7Var;
        this.c = j;
        this.f = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public nl7(m39 m39Var, int i, en7 en7Var, long j, long j2, int i2) {
        this.h = m39Var;
        this.d = i;
        this.b = en7Var;
        this.c = j;
        this.f = j2;
        this.e = i2;
    }
}
