package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fea implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final uv7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public fea(vfa vfaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, xa7 xa7Var, int i4) {
        this.a = (byte) 0;
        this.f = vfaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = xa7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fea.run():void");
    }

    public fea(xjb xjbVar, bjb bjbVar, int i, int i2, kgb kgbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = xjbVar;
        this.h = bjbVar;
        this.b = i;
        this.c = i2;
        this.n = kgbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
