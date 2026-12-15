package defpackage;

import org.telegram.tgnet.TLObject;
public final class seb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public seb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.run():void");
    }

    public seb(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tLObject;
    }
}
