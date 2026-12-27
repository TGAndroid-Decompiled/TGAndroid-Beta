package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ln7 implements Runnable {
    public final byte a = 3;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object h;

    public ln7(kq7 kq7Var, ArrayList arrayList, long j, long j2, int i, int i2) {
        this.f = kq7Var;
        this.h = arrayList;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln7.run():void");
    }

    public ln7(at7 at7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.f = at7Var;
        this.b = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.c = j2;
    }

    public ln7(at7 at7Var, long j, long j2, Integer num, int i, int i2) {
        this.f = at7Var;
        this.b = j;
        this.c = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public ln7(aa9 aa9Var, int i, at7 at7Var, long j, long j2, int i2) {
        this.f = aa9Var;
        this.d = i;
        this.h = at7Var;
        this.b = j;
        this.c = j2;
        this.e = i2;
    }
}
