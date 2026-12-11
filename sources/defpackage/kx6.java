package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kx6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kx6(TLObject tLObject, li7 li7Var, haa haaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = li7Var;
        this.b = haaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx6.run():void");
    }

    public kx6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public kx6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public kx6(TLRPC.TL_error tL_error, xkc xkcVar, xkc xkcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = xkcVar;
        this.d = xkcVar2;
    }
}
