package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dx5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dx5(TLRPC.TL_error tL_error, gw1 gw1Var, TLRPC.User user) {
        this.a = (byte) 4;
        this.b = tL_error;
        this.d = gw1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx5.run():void");
    }

    public dx5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    public dx5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
