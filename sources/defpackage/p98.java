package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p98 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public p98(he8 he8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 4;
        this.b = he8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p98.run():void");
    }

    public p98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
