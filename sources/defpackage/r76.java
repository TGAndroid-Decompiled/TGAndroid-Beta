package defpackage;

import org.telegram.tgnet.TLObject;
public final class r76 implements Runnable {
    public final byte a;
    public final TLObject b;
    public final int c;

    public r76(int i, TLObject tLObject) {
        this.a = (byte) 2;
        this.c = i;
        this.b = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r76.run():void");
    }

    public r76(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
