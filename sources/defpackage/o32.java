package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class o32 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;

    public o32(int i, uq2 uq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = uq2Var;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r12, org.telegram.tgnet.TLRPC.TL_error r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o32.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public o32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
