package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a55 implements Runnable {
    public final byte a = 0;
    public final rfc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public a55(d55 d55Var, String str, v45 v45Var, long j, long j2, rfc rfcVar) {
        this.e = d55Var;
        this.f = str;
        this.h = v45Var;
        this.c = j;
        this.d = j2;
        this.b = rfcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a55.run():void");
    }

    public a55(sxa sxaVar, rfc rfcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = sxaVar;
        this.b = rfcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
