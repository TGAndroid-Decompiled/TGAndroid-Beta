package defpackage;

import org.telegram.tgnet.TLRPC;
public final class taa implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final gr7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public taa(kca kcaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, z77 z77Var, int i4) {
        this.a = (byte) 0;
        this.f = kcaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = z77Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.taa.run():void");
    }

    public taa(rgb rgbVar, vfb vfbVar, int i, int i2, zcb zcbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = rgbVar;
        this.h = vfbVar;
        this.b = i;
        this.c = i2;
        this.n = zcbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
