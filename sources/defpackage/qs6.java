package defpackage;

import org.telegram.tgnet.TLObject;
public final class qs6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qs6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs6.run():void");
    }

    public qs6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tLObject;
        this.d = obj2;
    }
}
