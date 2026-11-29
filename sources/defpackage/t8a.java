package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t8a implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final kp7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public t8a(jaa jaaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, s67 s67Var, int i4) {
        this.a = (byte) 0;
        this.f = jaaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = s67Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t8a.run():void");
    }

    public t8a(seb sebVar, wdb wdbVar, int i, int i2, zab zabVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = sebVar;
        this.h = wdbVar;
        this.b = i;
        this.c = i2;
        this.n = zabVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
