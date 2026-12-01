package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g65 implements Runnable {
    public final byte a = 0;
    public final shc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public g65(j65 j65Var, String str, s55 s55Var, long j, long j2, shc shcVar) {
        this.e = j65Var;
        this.f = str;
        this.h = s55Var;
        this.c = j;
        this.d = j2;
        this.b = shcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g65.run():void");
    }

    public g65(wza wzaVar, shc shcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = wzaVar;
        this.b = shcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
