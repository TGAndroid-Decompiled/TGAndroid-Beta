package defpackage;

import org.telegram.tgnet.TLObject;
public final class twb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public twb(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.twb.run():void");
    }

    public twb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
