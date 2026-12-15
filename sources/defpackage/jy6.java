package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jy6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jy6(TLObject tLObject, mj7 mj7Var, qba qbaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = mj7Var;
        this.b = qbaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy6.run():void");
    }

    public jy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public jy6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public jy6(TLRPC.TL_error tL_error, zmc zmcVar, zmc zmcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = zmcVar;
        this.d = zmcVar2;
    }
}
