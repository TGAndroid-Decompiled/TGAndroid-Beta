package defpackage;

import org.telegram.tgnet.TLRPC;
public final class afa implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final nv7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public afa(qga qgaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, ab7 ab7Var, int i4) {
        this.a = (byte) 0;
        this.f = qgaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = ab7Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.afa.run():void");
    }

    public afa(ulb ulbVar, ykb ykbVar, int i, int i2, dib dibVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = ulbVar;
        this.h = ykbVar;
        this.b = i;
        this.c = i2;
        this.n = dibVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
