package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ona implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final r28 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ona(epa epaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, qh7 qh7Var, int i4) {
        this.a = (byte) 0;
        this.f = epaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = qh7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ona.run():void");
    }

    public ona(uub uubVar, ytb ytbVar, int i, int i2, crb crbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = uubVar;
        this.h = ytbVar;
        this.b = i;
        this.c = i2;
        this.n = crbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
