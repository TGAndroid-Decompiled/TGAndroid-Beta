package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qz6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qz6(TLObject tLObject, mk7 mk7Var, nca ncaVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = mk7Var;
        this.b = ncaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz6.run():void");
    }

    public qz6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public qz6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public qz6(TLRPC.TL_error tL_error, ubf ubfVar, ubf ubfVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = ubfVar;
        this.d = ubfVar2;
    }
}
