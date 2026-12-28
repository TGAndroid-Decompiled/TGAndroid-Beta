package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jy6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jy6(TLObject tLObject, gj7 gj7Var, taa taaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = gj7Var;
        this.b = taaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy6.run():void");
    }

    public jy6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public jy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public jy6(TLRPC.TL_error tL_error, d8f d8fVar, d8f d8fVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = d8fVar;
        this.d = d8fVar2;
    }
}
