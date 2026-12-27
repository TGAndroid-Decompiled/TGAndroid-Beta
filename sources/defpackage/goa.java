package defpackage;

import org.telegram.tgnet.TLRPC;
public final class goa implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final a38 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public goa(wpa wpaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, vh7 vh7Var, int i4) {
        this.a = (byte) 0;
        this.f = wpaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = vh7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.goa.run():void");
    }

    public goa(lvb lvbVar, qub qubVar, int i, int i2, urb urbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = lvbVar;
        this.h = qubVar;
        this.b = i;
        this.c = i2;
        this.n = urbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
