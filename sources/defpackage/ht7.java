package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ht7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ht7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
        this.f = obj4;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht7.a():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht7.run():void");
    }

    public ht7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ht7(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.d = obj2;
        this.f = obj3;
        this.e = tL_error;
    }

    public ht7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.e = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.f = tLObject;
    }
}
