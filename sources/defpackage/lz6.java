package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lz6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lz6(TLObject tLObject, pk7 pk7Var, nda ndaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = pk7Var;
        this.b = ndaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz6.run():void");
    }

    public lz6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public lz6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public lz6(TLRPC.TL_error tL_error, cqc cqcVar, cqc cqcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = cqcVar;
        this.d = cqcVar2;
    }
}
