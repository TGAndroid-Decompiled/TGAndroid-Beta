package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t85 implements Runnable {
    public final byte a = 1;
    public final xkc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public t85(w85 w85Var, String str, g85 g85Var, long j, long j2, xkc xkcVar) {
        this.e = w85Var;
        this.f = str;
        this.h = g85Var;
        this.c = j;
        this.d = j2;
        this.b = xkcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t85.run():void");
    }

    public t85(d3b d3bVar, xkc xkcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = d3bVar;
        this.b = xkcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
