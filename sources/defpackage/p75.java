package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p75 implements Runnable {
    public final byte a = 1;
    public final mkc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public p75(s75 s75Var, String str, b75 b75Var, long j, long j2, mkc mkcVar) {
        this.e = s75Var;
        this.f = str;
        this.h = b75Var;
        this.c = j;
        this.d = j2;
        this.b = mkcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p75.run():void");
    }

    public p75(m2b m2bVar, mkc mkcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = m2bVar;
        this.b = mkcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
