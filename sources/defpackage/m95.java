package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m95 implements Runnable {
    public final byte a = 0;
    public final xmc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public m95(p95 p95Var, String str, y85 y85Var, long j, long j2, xmc xmcVar) {
        this.e = p95Var;
        this.f = str;
        this.h = y85Var;
        this.c = j;
        this.d = j2;
        this.b = xmcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m95.run():void");
    }

    public m95(s4b s4bVar, xmc xmcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = s4bVar;
        this.b = xmcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
