package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ab5 implements Runnable {
    public final byte a = 1;
    public final d8f b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ab5(db5 db5Var, String str, oa5 oa5Var, long j, long j2, d8f d8fVar) {
        this.e = db5Var;
        this.f = str;
        this.h = oa5Var;
        this.c = j;
        this.d = j2;
        this.b = d8fVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab5.run():void");
    }

    public ab5(c3b c3bVar, d8f d8fVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = c3bVar;
        this.b = d8fVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
