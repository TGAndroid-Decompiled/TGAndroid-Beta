package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jh4 implements RequestDelegate {
    public final byte a;
    public final hi4 b;

    public jh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new d24(hi4Var, tLObject, (byte) 27));
                return;
            default:
                hi4Var.getClass();
                pl.e3(new ex2(hi4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
