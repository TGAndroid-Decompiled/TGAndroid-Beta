package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p95 implements Runnable {
    public final byte a = 0;
    public final cnc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public p95(s95 s95Var, String str, b95 b95Var, long j, long j2, cnc cncVar) {
        this.e = s95Var;
        this.f = str;
        this.h = b95Var;
        this.c = j;
        this.d = j2;
        this.b = cncVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p95.run():void");
    }

    public p95(v4b v4bVar, cnc cncVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = v4bVar;
        this.b = cncVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
