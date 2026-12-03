package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lba implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final zr7 f;
    public final Object h;
    public final Object n;
    public final Object r;

    public lba(cda cdaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, s87 s87Var, int i4) {
        this.a = (byte) 0;
        this.f = cdaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = s87Var;
        this.c = i4;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lba.run():void");
    }

    public lba(nhb nhbVar, rgb rgbVar, int i, int i2, vdb vdbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = nhbVar;
        this.h = rgbVar;
        this.b = i;
        this.c = i2;
        this.n = vdbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
