package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jr1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jr1(dyc dycVar, TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.b = dycVar;
        this.d = updates;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.run():void");
    }

    public jr1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
