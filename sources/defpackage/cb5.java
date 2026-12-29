package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cb5 implements Runnable {
    public final byte a = 0;
    public final ubf b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public cb5(fb5 fb5Var, String str, pa5 pa5Var, long j, long j2, ubf ubfVar) {
        this.e = fb5Var;
        this.f = str;
        this.h = pa5Var;
        this.c = j;
        this.d = j2;
        this.b = ubfVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb5.run():void");
    }

    public cb5(v4b v4bVar, ubf ubfVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = v4bVar;
        this.b = ubfVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
