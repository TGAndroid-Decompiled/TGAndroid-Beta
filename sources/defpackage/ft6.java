package defpackage;

import org.telegram.tgnet.TLObject;
public final class ft6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ft6(jxb jxbVar, yjf yjfVar, yjf yjfVar2) {
        this.a = (byte) 20;
        this.b = jxbVar;
        this.c = yjfVar;
        this.d = yjfVar2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft6.run():void");
    }

    public ft6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public ft6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public ft6(TLObject tLObject, gg7 gg7Var, n6a n6aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = gg7Var;
        this.b = n6aVar;
    }
}
