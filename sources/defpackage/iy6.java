package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iy6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public iy6(TLObject tLObject, lj7 lj7Var, pba pbaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = lj7Var;
        this.b = pbaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy6.run():void");
    }

    public iy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public iy6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public iy6(TLRPC.TL_error tL_error, xmc xmcVar, xmc xmcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = xmcVar;
        this.d = xmcVar2;
    }
}
