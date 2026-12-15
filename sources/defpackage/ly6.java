package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ly6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ly6(TLObject tLObject, oj7 oj7Var, sba sbaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = oj7Var;
        this.b = sbaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly6.run():void");
    }

    public ly6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public ly6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public ly6(TLRPC.TL_error tL_error, cnc cncVar, cnc cncVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = cncVar;
        this.d = cncVar2;
    }
}
