package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n95 implements Runnable {
    public final byte a = 0;
    public final zmc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public n95(q95 q95Var, String str, z85 z85Var, long j, long j2, zmc zmcVar) {
        this.e = q95Var;
        this.f = str;
        this.h = z85Var;
        this.c = j;
        this.d = j2;
        this.b = zmcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n95.run():void");
    }

    public n95(t4b t4bVar, zmc zmcVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = t4bVar;
        this.b = zmcVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}
