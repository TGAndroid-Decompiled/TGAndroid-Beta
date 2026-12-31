package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o01 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;

    public o01(int i, s8d s8dVar, TLRPC.Document document, int i2, ev0 ev0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = s8dVar;
        this.f = document;
        this.d = i2;
        this.e = ev0Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o01.run():void");
    }

    public o01(e11 e11Var, int i, Object obj, int i2, v01 v01Var, byte b) {
        this.a = b;
        this.b = e11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = v01Var;
    }

    public o01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public o01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public o01(TLObject tLObject, li9 li9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = li9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
