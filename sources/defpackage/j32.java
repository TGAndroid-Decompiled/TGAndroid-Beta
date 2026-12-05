package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class j32 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;

    public j32(int i, qq2 qq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = qq2Var;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r12, org.telegram.tgnet.TLRPC.TL_error r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j32.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public j32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
