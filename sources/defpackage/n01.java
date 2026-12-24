package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n01 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;

    public n01(int i, TLRPC.User user, TLRPC.Document document, int i2, dv0 dv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = dv0Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n01.run():void");
    }

    public n01(d11 d11Var, int i, Object obj, int i2, u01 u01Var, byte b) {
        this.a = b;
        this.b = d11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = u01Var;
    }

    public n01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public n01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public n01(TLObject tLObject, co9 co9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = co9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
