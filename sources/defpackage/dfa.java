package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dfa implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final qv7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public dfa(tga tgaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, db7 db7Var, int i4) {
        this.a = (byte) 0;
        this.f = tgaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = db7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dfa.run():void");
    }

    public dfa(zlb zlbVar, dlb dlbVar, int i, int i2, iib iibVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = zlbVar;
        this.h = dlbVar;
        this.b = i;
        this.c = i2;
        this.n = iibVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
