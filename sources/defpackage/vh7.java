package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class vh7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final int e;
    public final boolean f;
    public final Object h;
    public final Object n;
    public final Object r;

    public vh7(gj7 gj7Var, long j, int i, int i2, long j2, w9d w9dVar, boolean z, qo1 qo1Var) {
        this.h = gj7Var;
        this.c = j;
        this.b = i;
        this.e = i2;
        this.d = j2;
        this.n = w9dVar;
        this.f = z;
        this.r = qo1Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh7.run():void");
    }

    public vh7(TLObject tLObject, int i, long j, long j2, int i2, boolean z, Context context, String str) {
        this.h = tLObject;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = z;
        this.n = context;
        this.r = str;
    }
}
