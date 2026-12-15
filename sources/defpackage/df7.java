package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class df7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public df7(b7b b7bVar, lj7 lj7Var, long j) {
        this.a = (byte) 18;
        this.d = b7bVar;
        this.b = lj7Var;
        this.c = j;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r24, org.telegram.tgnet.TLRPC.TL_error r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df7.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public df7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public df7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
