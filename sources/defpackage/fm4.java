package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fm4 implements RequestDelegate {
    public final byte a;
    public final bn4 b;

    public fm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new hm4(bn4Var, tLObject, (byte) 1));
                return;
            default:
                bn4Var.getClass();
                cm.f3(new l43(bn4Var, tL_error, tLObject, (byte) 27));
                return;
        }
    }
}
