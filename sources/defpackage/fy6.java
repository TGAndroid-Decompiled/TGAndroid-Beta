package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fy6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fy6(TLObject tLObject, ij7 ij7Var, mba mbaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = ij7Var;
        this.b = mbaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy6.run():void");
    }

    public fy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public fy6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public fy6(TLRPC.TL_error tL_error, qmc qmcVar, qmc qmcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = qmcVar;
        this.d = qmcVar2;
    }
}
