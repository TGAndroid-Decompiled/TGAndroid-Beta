package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rz5 implements RequestDelegate {
    public final byte a;
    public final uz5 b;

    public rz5(uz5 uz5Var, byte b) {
        this.a = b;
        this.b = uz5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new sz5(uz5Var, tL_error, tLObject, (byte) 0));
                return;
            default:
                bm.g3(new ek5(uz5Var, tL_error, (byte) 16));
                return;
        }
    }
}
