package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fda implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final ut7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public fda(vea veaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, k97 k97Var, int i4) {
        this.a = (byte) 0;
        this.f = veaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = k97Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fda.run():void");
    }

    public fda(kjb kjbVar, oib oibVar, int i, int i2, ufb ufbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = kjbVar;
        this.h = oibVar;
        this.b = i;
        this.c = i2;
        this.n = ufbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
