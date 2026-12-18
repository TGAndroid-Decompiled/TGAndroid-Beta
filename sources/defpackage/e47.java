package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e47 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public e47(TLObject tLObject, ep7 ep7Var, lja ljaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = ep7Var;
        this.b = ljaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e47.run():void");
    }

    public e47(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public e47(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public e47(TLRPC.TL_error tL_error, yvc yvcVar, yvc yvcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = yvcVar;
        this.d = yvcVar2;
    }
}
