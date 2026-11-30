package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i55 implements Runnable {
    public final byte a = 0;
    public final ngc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public i55(l55 l55Var, String str, u45 u45Var, long j, long j2, ngc ngcVar) {
        this.e = l55Var;
        this.f = str;
        this.h = u45Var;
        this.c = j;
        this.d = j2;
        this.b = ngcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i55.run():void");
    }

    public i55(sya syaVar, ngc ngcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = syaVar;
        this.b = ngcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
