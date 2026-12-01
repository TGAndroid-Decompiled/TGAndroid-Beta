package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v1b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public v1b(TLObject tLObject, TLRPC.Document document) {
        this.a = (byte) 7;
        this.c = tLObject;
        this.b = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1b.run():void");
    }

    public v1b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
