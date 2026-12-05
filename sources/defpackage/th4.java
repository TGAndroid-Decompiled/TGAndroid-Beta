package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class th4 implements RequestDelegate {
    public final byte a;
    public final ri4 b;

    public th4(ri4 ri4Var, byte b) {
        this.a = b;
        this.b = ri4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ri4 ri4Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new d24(ri4Var, tLObject, (byte) 29));
                return;
            default:
                ri4Var.getClass();
                pl.e3(new dx2(ri4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
