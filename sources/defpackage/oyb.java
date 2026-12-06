package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oyb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public oyb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oyb.run():void");
    }

    public oyb(Object obj, TLRPC.TL_error tL_error, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = obj2;
    }
}
