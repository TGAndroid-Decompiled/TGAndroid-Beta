package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k95 implements Runnable {
    public final byte a = 0;
    public final qmc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public k95(n95 n95Var, String str, w85 w85Var, long j, long j2, qmc qmcVar) {
        this.e = n95Var;
        this.f = str;
        this.h = w85Var;
        this.c = j;
        this.d = j2;
        this.b = qmcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k95.run():void");
    }

    public k95(p4b p4bVar, qmc qmcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = p4bVar;
        this.b = qmcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
