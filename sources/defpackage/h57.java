package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h57 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public h57(TLObject tLObject, kq7 kq7Var, wka wkaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = kq7Var;
        this.b = wkaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h57.run():void");
    }

    public h57(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public h57(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public h57(TLRPC.TL_error tL_error, qhe qheVar, qhe qheVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = qheVar;
        this.d = qheVar2;
    }
}
