package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ef5 implements Runnable {
    public final byte a = 1;
    public final qhe b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ef5(hf5 hf5Var, String str, re5 re5Var, long j, long j2, qhe qheVar) {
        this.e = hf5Var;
        this.f = str;
        this.h = re5Var;
        this.c = j;
        this.d = j2;
        this.b = qheVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef5.run():void");
    }

    public ef5(geb gebVar, qhe qheVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = gebVar;
        this.b = qheVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
