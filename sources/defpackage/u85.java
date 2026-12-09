package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u85 implements Runnable {
    public final byte a = 1;
    public final glc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public u85(x85 x85Var, String str, h85 h85Var, long j, long j2, glc glcVar) {
        this.e = x85Var;
        this.f = str;
        this.h = h85Var;
        this.c = j;
        this.d = j2;
        this.b = glcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u85.run():void");
    }

    public u85(h3b h3bVar, glc glcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = h3bVar;
        this.b = glcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
