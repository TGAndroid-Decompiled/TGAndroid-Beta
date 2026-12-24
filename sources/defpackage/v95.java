package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v95 implements Runnable {
    public final byte a = 1;
    public final cqc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public v95(y95 y95Var, String str, j95 j95Var, long j, long j2, cqc cqcVar) {
        this.e = y95Var;
        this.f = str;
        this.h = j95Var;
        this.c = j;
        this.d = j2;
        this.b = cqcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v95.run():void");
    }

    public v95(o6b o6bVar, cqc cqcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = o6bVar;
        this.b = cqcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
