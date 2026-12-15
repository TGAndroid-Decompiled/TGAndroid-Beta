package defpackage;

import org.telegram.tgnet.TLObject;
public final class veb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public veb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.veb.run():void");
    }

    public veb(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tLObject;
    }
}
