package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e45 implements Runnable {
    public final byte a = 0;
    public final gfc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public e45(h45 h45Var, String str, z35 z35Var, long j, long j2, gfc gfcVar) {
        this.e = h45Var;
        this.f = str;
        this.h = z35Var;
        this.c = j;
        this.d = j2;
        this.b = gfcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e45.run():void");
    }

    public e45(kxa kxaVar, gfc gfcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = kxaVar;
        this.b = gfcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
