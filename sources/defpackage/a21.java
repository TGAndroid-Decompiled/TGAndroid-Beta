package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a21 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;

    public a21(int i, TLRPC.User user, TLRPC.Document document, int i2, pw0 pw0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = pw0Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a21.run():void");
    }

    public a21(q21 q21Var, int i, Object obj, int i2, h21 h21Var, byte b) {
        this.a = b;
        this.b = q21Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = h21Var;
    }

    public a21(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public a21(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public a21(TLObject tLObject, pu9 pu9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = pu9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
