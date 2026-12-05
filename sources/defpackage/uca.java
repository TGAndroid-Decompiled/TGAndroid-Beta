package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uca implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final nt7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public uca(kea keaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, e97 e97Var, int i4) {
        this.a = (byte) 0;
        this.f = keaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = e97Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uca.run():void");
    }

    public uca(bjb bjbVar, fib fibVar, int i, int i2, lfb lfbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = bjbVar;
        this.h = fibVar;
        this.b = i;
        this.c = i2;
        this.n = lfbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
