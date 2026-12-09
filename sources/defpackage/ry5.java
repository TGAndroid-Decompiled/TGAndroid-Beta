package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ry5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ry5(TLRPC.TL_error tL_error, kw1 kw1Var, TLRPC.User user) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.b = kw1Var;
        this.d = user;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry5.run():void");
    }

    public ry5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public ry5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
