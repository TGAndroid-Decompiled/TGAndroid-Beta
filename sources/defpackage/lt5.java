package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lt5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lt5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt5.run():void");
    }

    public lt5(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
