package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sda implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final nu7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public sda(ifa ifaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, ca7 ca7Var, int i4) {
        this.a = (byte) 0;
        this.f = ifaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = ca7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sda.run():void");
    }

    public sda(bkb bkbVar, fjb fjbVar, int i, int i2, kgb kgbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = bkbVar;
        this.h = fjbVar;
        this.b = i;
        this.c = i2;
        this.n = kgbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
