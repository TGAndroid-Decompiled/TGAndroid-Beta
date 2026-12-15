package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class pg6 implements RequestDelegate {
    public final byte a;
    public final qg6 b;
    public final int c;

    public pg6(qg6 qg6Var, int i, byte b) {
        this.a = b;
        this.b = qg6Var;
        this.c = i;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r13, org.telegram.tgnet.TLRPC.TL_error r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg6.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }
}
