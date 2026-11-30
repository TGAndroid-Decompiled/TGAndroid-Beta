package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t9a implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final hq7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public t9a(kba kbaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, a77 a77Var, int i4) {
        this.a = (byte) 0;
        this.f = kbaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = a77Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t9a.run():void");
    }

    public t9a(qfb qfbVar, ueb uebVar, int i, int i2, zbb zbbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = qfbVar;
        this.h = uebVar;
        this.b = i;
        this.c = i2;
        this.n = zbbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
