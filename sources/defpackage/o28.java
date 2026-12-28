package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o28 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public o28(jf8 jf8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 12;
        this.d = jf8Var;
        this.b = tL_error;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o28.run():void");
    }

    public o28(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
