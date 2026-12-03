package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b75 implements Runnable {
    public final byte a = 0;
    public final qic b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public b75(e75 e75Var, String str, n65 n65Var, long j, long j2, qic qicVar) {
        this.e = e75Var;
        this.f = str;
        this.h = n65Var;
        this.c = j;
        this.d = j2;
        this.b = qicVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b75.run():void");
    }

    public b75(q0b q0bVar, qic qicVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = q0bVar;
        this.b = qicVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
