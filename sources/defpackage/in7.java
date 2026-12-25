package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class in7 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object h;

    public in7(cq7 cq7Var, ArrayList arrayList, long j, long j2, int i, int i2) {
        this.f = cq7Var;
        this.h = arrayList;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in7.run():void");
    }

    public in7(qs7 qs7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.f = qs7Var;
        this.b = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.c = j2;
    }

    public in7(qs7 qs7Var, long j, long j2, Integer num, int i, int i2) {
        this.f = qs7Var;
        this.b = j;
        this.c = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public in7(f99 f99Var, int i, qs7 qs7Var, long j, long j2, int i2) {
        this.f = f99Var;
        this.d = i;
        this.h = qs7Var;
        this.b = j;
        this.c = j2;
        this.e = i2;
    }
}
