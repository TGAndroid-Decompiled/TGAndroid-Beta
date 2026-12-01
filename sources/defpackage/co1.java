package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class co1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public co1(ha2 ha2Var, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 16;
        this.b = ha2Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co1.run():void");
    }

    public co1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
