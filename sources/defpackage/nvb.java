package defpackage;

import org.telegram.tgnet.TLObject;
public final class nvb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public nvb(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nvb.run():void");
    }

    public nvb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
