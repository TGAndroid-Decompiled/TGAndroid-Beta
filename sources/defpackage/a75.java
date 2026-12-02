package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a75 implements Runnable {
    public final byte a = 0;
    public final qic b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public a75(d75 d75Var, String str, m65 m65Var, long j, long j2, qic qicVar) {
        this.e = d75Var;
        this.f = str;
        this.h = m65Var;
        this.c = j;
        this.d = j2;
        this.b = qicVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a75.run():void");
    }

    public a75(q0b q0bVar, qic qicVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = q0bVar;
        this.b = qicVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
