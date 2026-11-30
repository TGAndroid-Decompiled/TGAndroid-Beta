package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m8a implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final ap7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public m8a(eaa eaaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, y57 y57Var, int i4) {
        this.a = (byte) 0;
        this.f = eaaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = y57Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m8a.run():void");
    }

    public m8a(jeb jebVar, ndb ndbVar, int i, int i2, rab rabVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = jebVar;
        this.h = ndbVar;
        this.b = i;
        this.c = i2;
        this.n = rabVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
