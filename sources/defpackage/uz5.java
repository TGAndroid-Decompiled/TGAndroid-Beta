package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uz5 implements RequestDelegate {
    public final byte a;
    public final vz5 b;

    public uz5(vz5 vz5Var, byte b) {
        this.a = b;
        this.b = vz5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vz5 vz5Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new oz5(vz5Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                nm.h3(new va5(vz5Var, tL_error, (byte) 24));
                return;
        }
    }
}
