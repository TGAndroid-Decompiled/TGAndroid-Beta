package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class de5 implements Runnable {
    public final byte a = 0;
    public final yvc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public de5(ge5 ge5Var, String str, pd5 pd5Var, long j, long j2, yvc yvcVar) {
        this.e = ge5Var;
        this.f = str;
        this.h = pd5Var;
        this.c = j;
        this.d = j2;
        this.b = yvcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de5.run():void");
    }

    public de5(pcb pcbVar, yvc yvcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = pcbVar;
        this.b = yvcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
