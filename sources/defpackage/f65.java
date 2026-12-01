package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f65 implements Runnable {
    public final byte a = 0;
    public final phc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public f65(i65 i65Var, String str, r55 r55Var, long j, long j2, phc phcVar) {
        this.e = i65Var;
        this.f = str;
        this.h = r55Var;
        this.c = j;
        this.d = j2;
        this.b = phcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f65.run():void");
    }

    public f65(tza tzaVar, phc phcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = tzaVar;
        this.b = phcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
