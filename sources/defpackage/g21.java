package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g21 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;

    public g21(int i, TLRPC.User user, TLRPC.Document document, int i2, uw0 uw0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = uw0Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g21.run():void");
    }

    public g21(w21 w21Var, int i, Object obj, int i2, n21 n21Var, byte b) {
        this.a = b;
        this.b = w21Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = n21Var;
    }

    public g21(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public g21(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public g21(TLObject tLObject, vh9 vh9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = vh9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
