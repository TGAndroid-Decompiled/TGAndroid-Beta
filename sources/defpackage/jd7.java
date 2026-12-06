package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class jd7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public jd7(v4b v4bVar, qh7 qh7Var, long j) {
        this.a = (byte) 18;
        this.d = v4bVar;
        this.b = qh7Var;
        this.c = j;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r24, org.telegram.tgnet.TLRPC.TL_error r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd7.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public jd7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public jd7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
