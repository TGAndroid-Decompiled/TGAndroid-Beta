package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j75 implements Runnable {
    public final byte a = 1;
    public final fkc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public j75(m75 m75Var, String str, v65 v65Var, long j, long j2, fkc fkcVar) {
        this.e = m75Var;
        this.f = str;
        this.h = v65Var;
        this.c = j;
        this.d = j2;
        this.b = fkcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j75.run():void");
    }

    public j75(d2b d2bVar, fkc fkcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = d2bVar;
        this.b = fkcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
