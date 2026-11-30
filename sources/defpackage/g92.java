package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g92 implements RequestDelegate {
    public final byte a;
    public final n92 b;

    public g92(n92 n92Var, byte b) {
        this.a = b;
        this.b = n92Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new qn1(n92Var, tL_error, tLObject));
                return;
            case 1:
                hl.d3(new i92(n92Var, (byte) 1));
                return;
            default:
                n92Var.getClass();
                hl.d3(new i92(n92Var, (byte) 4));
                return;
        }
    }
}
