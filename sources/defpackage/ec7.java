package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class ec7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public ec7(j0b j0bVar, gg7 gg7Var, long j) {
        this.a = (byte) 18;
        this.d = j0bVar;
        this.b = gg7Var;
        this.c = j;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r25, defpackage.jxb r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec7.run(org.telegram.tgnet.TLObject, jxb):void");
    }

    public ec7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public ec7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
