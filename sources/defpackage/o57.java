package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o57 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public o57(TLObject tLObject, pq7 pq7Var, ela elaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = pq7Var;
        this.b = elaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o57.run():void");
    }

    public o57(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public o57(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public o57(TLRPC.TL_error tL_error, kyc kycVar, kyc kycVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = kycVar;
        this.d = kycVar2;
    }
}
