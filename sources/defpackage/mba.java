package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mba implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final as7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public mba(dda ddaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, u87 u87Var, int i4) {
        this.a = (byte) 0;
        this.f = ddaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = u87Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mba.run():void");
    }

    public mba(ohb ohbVar, sgb sgbVar, int i, int i2, wdb wdbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = ohbVar;
        this.h = sgbVar;
        this.b = i;
        this.c = i2;
        this.n = wdbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
